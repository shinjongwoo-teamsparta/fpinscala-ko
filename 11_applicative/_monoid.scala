package ko.ch11

// ══════════════════════════════════════════════════════════════════
// 11장 공용 추상 — Monoid
//
// Validated Applicative 의 오류 누적(`map2` 에서 두 Invalid 를 combine)과
// Foldable 의 `foldMap` 에 쓰인다. 이 챕터가 독립적으로 컴파일되도록
// 작은 판본을 여기 두었다.
//
// 주의 — 이름 충돌
// ---------------
// 다른 챕터(ko.ch09 등)에 있을 Monoid 와 패키지가 다르므로 충돌하지
// 않는다. 필요한 최소 인터페이스만 담는다.
// ══════════════════════════════════════════════════════════════════

trait Monoid[A]:
  def combine(a1: A, a2: A): A
  def empty: A

object Monoid:
  val stringMonoid: Monoid[String] = new:
    def combine(a1: String, a2: String) = a1 + a2
    val empty = ""

  def listMonoid[A]: Monoid[List[A]] = new:
    def combine(a1: List[A], a2: List[A]) = a1 ++ a2
    val empty: List[A] = Nil

  val intAddition: Monoid[Int] = new:
    def combine(x: Int, y: Int) = x + y
    val empty = 0
