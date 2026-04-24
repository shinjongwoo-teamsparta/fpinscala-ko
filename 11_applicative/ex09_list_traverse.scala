package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.13a — Traverse[List]
//
// List 에 대한 Traverse 인스턴스 — 사실 List 는 이 챕터 전에 이미 익숙.
//
//   def listTraverse: Traverse[List]
//     .traverse[G: Applicative, A, B](as: List[A])(f: A => G[B]): G[List[B]]
//
// 힌트:
//   · as.foldRight(G.unit(List())) { (a, acc) => f(a).map2(acc)(_ :: _) }
//
// 12.1 의 traverse 와 구현이 거의 똑같다. 차이는 "trait 기반 Traverse 인스턴스
// 로 되돌려 준다" 는 포장 뿐.
// ══════════════════════════════════════════════════════════════════

object Ex09:

  def listTraverse: Traverse[List] = ???
