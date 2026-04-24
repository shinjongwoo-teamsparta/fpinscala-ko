package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.13d — Traverse[Map[K, _]]
//
//   def mapTraverse[K]: Traverse[Map[K, _]]
//     .traverse[G: Applicative, A, B](m: Map[K, A])(f: A => G[B]): G[Map[K, B]]
//
// 힌트 — Map 은 foldLeft 가 된다. 초깃값 `G.unit(Map.empty[K, B])` 에
// 각 (k, a) 마다 `acc.map2(f(a))((m, b) => m + (k -> b))`.
// ══════════════════════════════════════════════════════════════════

object Ex12:

  def mapTraverse[K]: Traverse[[x] =>> Map[K, x]] = ???
