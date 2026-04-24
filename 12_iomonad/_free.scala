package ko.ch12

// ══════════════════════════════════════════════════════════════════
// 12장 공용 ADT: Free 모나드
//
// 책 13장의 IO 모나드 유도 과정을 요약하면 이렇다.
//
//   IO0  ← 단순 thunk. side-effect 를 모노이드로 감싼 수준.
//   IO1  ← 타입 파라미터 추가. map/flatMap 이 생기지만 run 이 재귀호출이라
//         스택이 터진다.
//   IO2a ← IO 를 ADT (Return/Suspend/FlatMap) 로. run 을 트램폴린 반복문
//         으로 풀어 스택-세이프 달성. 단 IO1 에 있던 "함수 호출 체이닝"
//         문제는 여기서 해결된다.
//   IO2b ← 위 ADT 가 IO 전용이 아님을 관찰. 같은 모양으로 TailRec.
//   IO2c ← thunk 를 `Par` 로 바꾸면 비동기 IO 까지 표현. 단 Par 에만
//         묶여 있는 게 아쉽다.
//   IO3  ← Par 자리에 임의의 F[_] 를 끼운 "자유 모나드" Free[F, A].
//         인터프리터 `run` 은 Monad[F] 만 있으면 어떤 F 에도 동작.
//
// 이 파일은 IO3 단계의 Free 를 그대로 옮긴다. 학습자가 채울 메서드
// (ex01..ex04) 는 각 `exNN_*.scala` 의 `object ExNN` 로 분리해 두고, 이
// enum/companion 본체에서는 그 object 로 forwarding 만 한다.
//
// 이렇게 하는 이유는 다른 챕터 (예: 10_monads/_monad.scala) 와 같다.
// 한 exercise = 한 파일 규약을 유지하면서도 호출부(`fa.run`, `fa.translate`
// 등)는 책과 동일한 모양을 쓰게 해 준다.
//
// 이름 주의:
//   - ko.ch12.Free        : 이 파일의 enum.
//   - Free.Return / Suspend / FlatMap : 세 생성자.
//   - Free.runTrampoline  : Free[Function0, A] 전용 extension.
//   - fa.run              : 임의 F 에 대해 Monad[F] 요구.
// ══════════════════════════════════════════════════════════════════

enum Free[F[_], A]:
  /** 순수 값. side-effect 없이 a 를 그대로 들고 있다. */
  case Return(a: A)

  /** F 로 감싼 effect 한 단계. 해석기가 F 위에서 풀어 낸다. */
  case Suspend(s: F[A])

  /**
   * 왼쪽 Free 의 결과를 받아 다음 Free 를 만들어 내는 continuation.
   * `flatMap` 을 즉시 해석하지 않고 값(tree) 으로 들고 다니는 게 핵심.
   */
  case FlatMap[F[_], A, B](
      s: Free[F, A],
      f: A => Free[F, B]
  ) extends Free[F, B]

  /**
   * 두 Free 를 이어 붙이는 표준 정의. 실제 해석은 `run` / `runTrampoline` /
   * `runFree` 가 맡는다. 여기서는 그냥 FlatMap 으로 감싸기만 한다.
   */
  def flatMap[B](f: A => Free[F, B]): Free[F, B] =
    FlatMap(this, f)

  def map[B](f: A => B): Free[F, B] =
    flatMap(a => Return(f(a)))

  // ── ex03 — generic run ──────────────────────────────────────────
  //
  // Monad[F] 가 주어졌을 때 Free[F, A] 를 F[A] 로 "접어" 준다.
  // 실제 구현은 ex03_run.scala 에.
  def run(using F: Monad[F]): F[A] =
    Ex03.run(this)

  /**
   * 왼쪽으로 중첩된 FlatMap 을 오른쪽으로 재결합해, 결과가 반드시 다음 중
   * 하나가 되게 만든다:
   *   - Return(a)
   *   - Suspend(fa)
   *   - FlatMap(Suspend(fa), k)
   *
   * 이 정규화가 있기 때문에 `run` / `runFree` 의 패턴 매칭이 3 가지 케이스
   * 만으로 모든 Free 를 다룰 수 있다. 책이 이미 채워 준 구현을 그대로 둔다.
   */
  @annotation.tailrec
  final def step: Free[F, A] = this match
    case FlatMap(FlatMap(fx, f), g) =>
      fx.flatMap(x => f(x).flatMap(y => g(y))).step
    case FlatMap(Return(x), f) => f(x).step
    case _                     => this

  /**
   * F 를 다른 type constructor G 로 해석하면서 바로 G[A] 를 얻는 가장
   * 일반적인 인터프리터. `step` 정규화를 전제로 3 개 케이스만 본다.
   * 책이 이미 채워 준 구현.
   */
  def runFree[G[_]](t: [x] => F[x] => G[x])(using G: Monad[G]): G[A] =
    step match
      case Return(a)              => G.unit(a)
      case Suspend(r)             => t(r)
      case FlatMap(Suspend(r), f) => t(r).flatMap(a => f(a).runFree(t))
      case FlatMap(_, _) =>
        sys.error("Impossible, since `step` eliminates these cases")

  // ── ex04 — F → G 로 번역만 하기 ─────────────────────────────────
  //
  // runFree 와 같은 자연변환(t) 을 받지만, 해석하지 않고 "타입만 바꾼 Free"
  // 를 돌려준다. 실제 구현은 ex04_translate.scala 에.
  def translate[G[_]](fToG: [x] => F[x] => G[x]): Free[G, A] =
    Ex04.translate(this)(fToG)

end Free

object Free:

  // ── ex01 — Free[F, _] 의 Monad 인스턴스 ─────────────────────────
  //
  // 어떤 F[_] 이든 `Free[F, _]` 는 공짜로 Monad 가 된다 — 그래서 "free"
  // monad 라고 부른다. 실제 구현은 ex01_freeMonad.scala 에.
  given freeMonad[F[_]]: Monad[[x] =>> Free[F, x]] with
    def unit[A](a: => A): Free[F, A] = Ex01.freeMonadUnit(a)
    extension [A](fa: Free[F, A])
      def flatMap[B](f: A => Free[F, B]): Free[F, B] =
        Ex01.freeMonadFlatMap(fa)(f)

  // ── ex02 — runTrampoline ────────────────────────────────────────
  //
  // F = Function0 로 고정된 특수한 인터프리터. 꼬리재귀 루프로 Free 트리를
  // 소비한다. Monad 인스턴스를 쓰지 않고도 스택-세이프하게 실행 가능하다는
  // 점이 의의. 실제 구현은 ex02_runTrampoline.scala 에.
  extension [A](fa: Free[Function0, A])
    def runTrampoline: A = Ex02.runTrampoline(fa)
