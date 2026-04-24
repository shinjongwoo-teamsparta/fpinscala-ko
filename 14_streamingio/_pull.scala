package ko.ch14

// ══════════════════════════════════════════════════════════════════
// 14장 공용 ADT: Pull[O, R]
//
// 책 15장의 1) 명령형 I/O → 2) Simple Pull 까지를 이식. 파일 I/O 나
// F[_] 로 추상화된 effectful Pull 은 학습 범위에서 제외하고, 순수
// 값을 스트림처럼 흘리는 `Pull[O, R]` 의 콤비네이터만 다룬다.
//
// Pull[O, R] 의 의미
//   O   — 매 step 마다 내보내는 "출력" 원소의 타입.
//   R   — 스트림이 끝날 때 최종적으로 돌려주는 "결과" 타입.
//
// 세 가지 생성자
//   Result(r)          — 출력 없이 결과 r 만 돌려준다.
//   Output(o)          — 원소 o 를 하나 내보낸 뒤 Unit 결과로 끝.
//   FlatMap(src, f)    — src 의 결과를 받아 f 로 다음 Pull 을 이어붙인다.
//
// 기본 콤비네이터 (step, fold, flatMap, map, >>, repeat, uncons, take,
// mapOutput, filter, count, mapAccumulate) 는 책 본문이 이미 소개한
// 예제라 이 파일에 완성된 채로 유지한다. 학습자가 채울 것은 exNN 파일.
// ══════════════════════════════════════════════════════════════════

enum Pull[+O, +R]:
  case Result[+R](result: R) extends Pull[Nothing, R]
  case Output[+O](value: O) extends Pull[O, Unit]
  case FlatMap[X, +O, +R](source: Pull[O, X], f: X => Pull[O, R]) extends Pull[O, R]

  /** 한 step 만 풀어 본다. Left 면 끝(R), Right 면 (출력 하나, 남은 Pull). */
  def step: Either[R, (O, Pull[O, R])] = this match
    case Result(r) => Left(r)
    case Output(o) => Right(o, Pull.done)
    case FlatMap(source, f) =>
      source match
        case FlatMap(s2, g) => s2.flatMap(x => g(x).flatMap(y => f(y))).step
        case other => other.step match
          case Left(r) => f(r).step
          case Right((hd, tl)) => Right((hd, tl.flatMap(f)))

  /** 모든 출력을 접어 (최종 결과, 누적값) 을 돌려준다. */
  @annotation.tailrec
  final def fold[A](init: A)(f: (A, O) => A): (R, A) =
    step match
      case Left(r) => (r, init)
      case Right((hd, tl)) => tl.fold(f(init, hd))(f)

  /** 출력된 원소들을 순서대로 모은 List. */
  def toList: List[O] =
    fold(List.newBuilder[O])((bldr, o) => bldr += o)(1).result

  def flatMap[O2 >: O, R2](f: R => Pull[O2, R2]): Pull[O2, R2] =
    FlatMap(this, f)

  /** 결과를 버리고 다음 Pull 로 이어 붙인다. */
  def >>[O2 >: O, R2](next: => Pull[O2, R2]): Pull[O2, R2] =
    flatMap(_ => next)

  def map[R2](f: R => R2): Pull[O, R2] =
    flatMap(r => Result(f(r)))

  /** 결과를 버리고 Unit 로 바꾼다. */
  def void: Pull[O, Unit] = map(_ => ())

  def repeat: Pull[O, Nothing] =
    this >> repeat

  /** "결과로 한 step 의 결과를 돌려주는" Pull — 한 번 엿보기 위한 편의. */
  def uncons: Pull[Nothing, Either[R, (O, Pull[O, R])]] =
    Pull.done >> Result(step)

  def take(n: Int): Pull[O, Option[R]] =
    if n <= 0 then Result(None)
    else uncons.flatMap:
      case Left(r) => Result(Some(r))
      case Right((hd, tl)) => Output(hd) >> tl.take(n - 1)

  def mapOutput[O2](f: O => O2): Pull[O2, R] =
    uncons.flatMap:
      case Left(r) => Result(r)
      case Right((hd, tl)) => Output(f(hd)) >> tl.mapOutput(f)

  def filter(p: O => Boolean): Pull[O, R] =
    uncons.flatMap:
      case Left(r) => Result(r)
      case Right((hd, tl)) =>
        (if p(hd) then Output(hd) else Pull.done) >> tl.filter(p)

  def count: Pull[Int, R] =
    def go(total: Int, p: Pull[O, R]): Pull[Int, R] =
      p.uncons.flatMap:
        case Left(r) => Result(r)
        case Right((_, tl)) =>
          val newTotal = total + 1
          Output(newTotal) >> go(newTotal, tl)
    Output(0) >> go(0, this)

  /** 상태 S 를 들고 다니며 각 출력을 변환. 뒤 exercise 에서 재료로 쓴다. */
  def mapAccumulate[S, O2](init: S)(f: (S, O) => (S, O2)): Pull[O2, (S, R)] =
    uncons.flatMap:
      case Left(r) => Result((init, r))
      case Right((hd, tl)) =>
        val (s, out) = f(init, hd)
        Output(out) >> tl.mapAccumulate(s)(f)

object Pull:
  val done: Pull[Nothing, Unit] = Result(())

  def fromList[O](os: List[O]): Pull[O, Unit] =
    os match
      case Nil => done
      case hd :: tl => Output(hd) >> fromList(tl)

  def fromLazyList[O](os: LazyList[O]): Pull[O, Unit] =
    os match
      case LazyList() => done
      case hd #:: tl => Output(hd) >> fromLazyList(tl)

  /** R 을 시드로 받아 Left 면 종료·Right 면 한 원소 내보내고 다음 시드. */
  def unfold[O, R](init: R)(f: R => Either[R, (O, R)]): Pull[O, R] =
    f(init) match
      case Left(r) => Result(r)
      case Right((o, r2)) => Output(o) >> unfold(r2)(f)

  def continually[O](o: O): Pull[O, Nothing] =
    Output(o) >> continually(o)

  // flatMapOutput — exercise 에서 Stream 을 조합할 때 쓴다.
  extension [O](self: Pull[O, Unit])
    def flatMapOutput[O2](f: O => Pull[O2, Unit]): Pull[O2, Unit] =
      self.uncons.flatMap:
        case Left(()) => Result(())
        case Right((hd, tl)) =>
          f(hd) >> tl.flatMapOutput(f)
end Pull
