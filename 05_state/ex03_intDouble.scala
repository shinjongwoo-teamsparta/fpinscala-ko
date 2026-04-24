package ko.ch05

// ══════════════════════════════════════════════════════════════════
// Exercise 6.3 — intDouble / doubleInt / double3
//
// Int 와 Double 을 짝지어 내놓는 세 액션. 핵심은 "RNG 를 한 방향으로만
// 흘려 보내기" — 첫 번째 액션이 내놓은 다음 RNG 를 두 번째 액션의
// 입력으로 써야 두 값이 서로 다르게 나온다.
//
// 시그니처
//   def intDouble(rng: RNG): ((Int, Double), RNG)
//   def doubleInt(rng: RNG): ((Double, Int), RNG)
//   def double3(rng: RNG): ((Double, Double, Double), RNG)
// ══════════════════════════════════════════════════════════════════

object Ex03:
  def intDouble(rng: RNG): ((Int, Double), RNG) = ???

  def doubleInt(rng: RNG): ((Double, Int), RNG) = ???

  def double3(rng: RNG): ((Double, Double, Double), RNG) = ???
