package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.8 — 두 Applicative 의 product
//
// Applicative 는 합성에 잘 닫혀 있다. 두 Applicative[F], Applicative[G] 가
// 있으면, 각 자리마다 짝을 이루는 `Applicative[(F[x], G[x])]` 를 만들 수 있다.
//
//   def product[F[_], G[_]](F: Applicative[F], G: Applicative[G]):
//     Applicative[[x] =>> (F[x], G[x])]
//
// 힌트:
//   · unit(a)       = (F.unit(a), G.unit(a))
//   · apply 또는 map2 를 각 자리별로 수행
//
// 법칙: F, G 가 Applicative 법칙을 만족하면 product 도 만족한다
// (Exercise 12.7 참고).
// ══════════════════════════════════════════════════════════════════

object Ex06:

  def product[F[_], G[_]](
    F: Applicative[F], G: Applicative[G]
  ): Applicative[[x] =>> (F[x], G[x])] =
    ???
