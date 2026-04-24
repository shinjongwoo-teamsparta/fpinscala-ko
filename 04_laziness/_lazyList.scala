package ko.ch04

// ══════════════════════════════════════════════════════════════════
// 04장 공용 ADT: LazyList (지연 평가 리스트)
//
// 책의 core ADT. `case class`/`enum` 이 아니라 함수 head/tail 을 들고
// 있는 `Cons` 가 핵심 — head 와 tail 이 모두 by-name 으로 평가된다.
//
//   case Cons(h: () => A, t: () => LazyList[A])
//
// 이로써 리스트 전체가 미리 구성되지 않고, 요청될 때마다 한 칸씩
// "강제(force)" 된다. 무한 리스트(ones, from, fibs 등)의 표현을
// 가능하게 해 주는 정확히 그 메커니즘이다.
//
// ※ 주의: Scala 표준 라이브러리에도 scala.LazyList 가 있다. 학습용으로
// 직접 구현하는 이 타입은 ko.ch04.LazyList 이며, 테스트 헬퍼에서는
// scala.LazyList 를 `SLazyList` 로 별칭해 구분한다.
//
// ── companion 의 예제 코드 ─────────────────────────────────────────
// apply, cons, empty 는 책이 예제로 먼저 소개한 smart constructor.
// foldRight/exists/find 는 이후 exercise 에서 활용하는 기본 도구.
// ══════════════════════════════════════════════════════════════════

enum LazyList[+A]:
  case Empty
  case Cons(h: () => A, t: () => LazyList[A])

  // `=>` 의 오른쪽이 B 이면 by-name. f 의 두 번째 인자도 by-name 이므로
  // 평가를 미룰 수 있다. exists 처럼 단락 평가(short-circuit)가 가능한
  // 연산을 표현하는 열쇠.
  def foldRight[B](z: => B)(f: (A, => B) => B): B =
    this match
      case Cons(h, t) => f(h(), t().foldRight(z)(f))
      case _          => z

  def exists(p: A => Boolean): Boolean =
    foldRight(false)((a, b) => p(a) || b)

  @annotation.tailrec
  final def find(f: A => Boolean): Option[A] = this match
    case Empty      => None
    case Cons(h, t) => if f(h()) then Some(h()) else t().find(f)

object LazyList:
  // head 와 tail 을 각각 캐시(lazy val)해서, 한 번만 평가되도록 한다.
  // 같은 셀을 여러 번 강제해도 원 계산은 최초 한 번만 수행.
  def cons[A](hd: => A, tl: => LazyList[A]): LazyList[A] =
    lazy val head = hd
    lazy val tail = tl
    Cons(() => head, () => tail)

  def empty[A]: LazyList[A] = Empty

  def apply[A](as: A*): LazyList[A] =
    if as.isEmpty then empty
    else cons(as.head, apply(as.tail*))

  // 무한히 1 을 내놓는 LazyList. 자기 자신을 tail 로 참조한다.
  // 책이 예제로 미리 정의해 두는 대표적 무한 스트림.
  val ones: LazyList[Int] = LazyList.cons(1, ones)
