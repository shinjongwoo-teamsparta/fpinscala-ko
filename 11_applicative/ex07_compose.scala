package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.9 — 두 Applicative 의 compose (functor 합성)
//
// product 와 달리 이쪽은 **중첩** 합성:
//
//   def compose[F[_], G[_]](F: Applicative[F], G: Applicative[G]):
//     Applicative[[x] =>> F[G[x]]]
//
// 즉 F[G[A]] 를 한 덩어리로 보고 그 위에 Applicative 연산을 준다.
//
// 힌트:
//   · unit(a)                          = F.unit(G.unit(a))
//   · map2 on F[G[_]] : 바깥은 F.map2,
//     그 안에 G.map2(가, 나)(f) 를 돌린다.
//
// Monad 는 이렇게 합성되지 않는다(12.20 의 composeM 이 별도 제약을 요구).
// ══════════════════════════════════════════════════════════════════

object Ex07:

  def compose[F[_], G[_]](
    F: Applicative[F], G: Applicative[G]
  ): Applicative[[x] =>> F[G[x]]] =
    ???
