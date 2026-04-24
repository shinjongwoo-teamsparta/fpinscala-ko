package ko.ch03

// ══════════════════════════════════════════════════════════════════
// Exercise 4.2 — Option.variance
//
// mean 을 한 번 구해 m 이라 하고, 각 x 에 대한 (x - m)^2 의 평균이
// 분산이다. 입력이 비어 있으면 None.
//
// 힌트: mean 이 이미 Option[Double] 을 돌려 주므로 flatMap 으로 엮으면
// `if empty then None` 같은 분기를 직접 쓸 필요가 없다.
//
// 시그니처
//   def variance(xs: Seq[Double]): Option[Double]
// ══════════════════════════════════════════════════════════════════

object Ex02:
  def variance(xs: Seq[Double]): Option[Double] = ???
