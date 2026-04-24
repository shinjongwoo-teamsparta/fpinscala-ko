package ko.ch05

// ══════════════════════════════════════════════════════════════════
// Exercise 6.1 — RNG.nonNegativeInt
//
// rng.nextInt 는 Int.MinValue ~ Int.MaxValue 전 구간을 돌려준다. 여기서
// 음수를 "뒤집어" 0 이상인 Int 만 내놓는 새 액션을 만든다.
//
// 주의: Int.MinValue 는 절댓값을 취하면 오버플로우가 난다 (-Int.MinValue
// 가 Int 범위를 벗어남). -(i + 1) 같은 식으로 대응하거나, MinValue 를
// 따로 처리해야 한다.
//
// 시그니처
//   def nonNegativeInt(rng: RNG): (Int, RNG)
// ══════════════════════════════════════════════════════════════════

object Ex01:
  def nonNegativeInt(rng: RNG): (Int, RNG) = ???
