package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.18 — 두 Traverse 의 합성
//
// F, G 가 Traverse 이면 F[G[_]] 도 Traverse.
//
//   def compose[F[_], G[_]](F: Traverse[F], G: Traverse[G]): Traverse[[x] =>> F[G[x]]]
//
// 핵심은 합성된 traverse 한 줄:
//
//   fa.traverse(ga => ga.traverse(f))
//
// 즉 "바깥 F 를 traverse 하면서 각 G[A] 를 또 traverse" — 중첩 루프의
// pure functional 표현.
// ══════════════════════════════════════════════════════════════════

object Ex17:

  def compose[F[_], G[_]](F: Traverse[F], G: Traverse[G]): Traverse[[x] =>> F[G[x]]] =
    ???
