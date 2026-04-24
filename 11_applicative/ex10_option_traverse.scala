package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.13b — Traverse[Option]
//
//   def optionTraverse: Traverse[Option]
//     .traverse[G: Applicative, A, B](oa: Option[A])(f: A => G[B]): G[Option[B]]
//
// 힌트 — 케이스 분석 두 줄:
//   · None    → G.unit(None)
//   · Some(a) → f(a).map(Some(_))
// ══════════════════════════════════════════════════════════════════

object Ex10:

  def optionTraverse: Traverse[Option] = ???
