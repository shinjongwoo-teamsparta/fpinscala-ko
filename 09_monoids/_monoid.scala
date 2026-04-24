package ko.ch09

// ══════════════════════════════════════════════════════════════════
// 09장 공용 추상: Monoid 타입클래스
//
// Monoid[A] 는 결합 법칙을 만족하는 이항 연산 combine 과 항등원 empty
// 로 이루어진 대수 구조. 본 챕터의 모든 exercise 는 이 trait 위에
// 다양한 인스턴스와 파생 함수를 정의해 간다.
//
// 법칙
//   associativity : combine(a, combine(b, c)) == combine(combine(a, b), c)
//   identity      : combine(a, empty) == a == combine(empty, a)
//
// 아래 stringMonoid, listMonoid, dual 은 책 본문의 예제 코드.
// 각 exercise 에서 자유로이 호출해도 된다.
// ══════════════════════════════════════════════════════════════════

trait Monoid[A]:
  def combine(a1: A, a2: A): A
  def empty: A

object Monoid:

  /** 문자열 연결 monoid — 책 예제. */
  val stringMonoid: Monoid[String] = new:
    def combine(a1: String, a2: String) = a1 + a2
    val empty = ""

  /** 표준 scala.List 연결 monoid — 책 예제. */
  def listMonoid[A]: Monoid[List[A]] = new:
    def combine(a1: List[A], a2: List[A]) = a1 ++ a2
    val empty = Nil

  /** 주어진 monoid 의 쌍대 — combine 인자의 순서만 뒤집는다.
    * 모든 monoid 는 이렇게 쌍대를 가진다. 책 예제. */
  def dual[A](m: Monoid[A]): Monoid[A] = new:
    def combine(x: A, y: A): A = m.combine(y, x)
    val empty = m.empty
