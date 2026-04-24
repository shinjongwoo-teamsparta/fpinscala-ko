package ko.ch14

// ══════════════════════════════════════════════════════════════════
// Monoid — 14장에서 tally/exists 를 정의할 때 쓰는 최소 인터페이스.
//
// 원본은 ko.ch09(Monoids)/answers.monoids.Monoid 에 풍부한 인스턴스가
// 있으나, 14장 학습본은 다른 챕터 의존을 피하기 위해 챕터 내부에서
// 필요한 것만 재정의한다.
// ══════════════════════════════════════════════════════════════════

trait Monoid[A]:
  def combine(a1: A, a2: A): A
  def empty: A

object Monoid:
  val intAddition: Monoid[Int] = new:
    def combine(x: Int, y: Int): Int = x + y
    def empty: Int = 0

  val intMultiplication: Monoid[Int] = new:
    def combine(x: Int, y: Int): Int = x * y
    def empty: Int = 1

  val stringConcat: Monoid[String] = new:
    def combine(x: String, y: String): String = x + y
    def empty: String = ""

  val booleanOr: Monoid[Boolean] = new:
    def combine(x: Boolean, y: Boolean): Boolean = x || y
    def empty: Boolean = false

  val booleanAnd: Monoid[Boolean] = new:
    def combine(x: Boolean, y: Boolean): Boolean = x && y
    def empty: Boolean = true
