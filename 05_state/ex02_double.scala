package ko.ch05

// ══════════════════════════════════════════════════════════════════
// Exercise 6.2 — RNG.double
//
// 0 <= d < 1 구간의 Double 을 내놓는 액션. nonNegativeInt 로부터 만들면
// 편하다. Int.MaxValue 보다 한 칸 큰 값 (Int.MaxValue.toDouble + 1) 으로
// 나누어 상한을 1 미만으로 잡는 것이 정석.
//
// 시그니처
//   def double(rng: RNG): (Double, RNG)
// ══════════════════════════════════════════════════════════════════

object Ex02:
  def double(rng: RNG): (Double, RNG) = ???
