package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.7 (3/4) — LazyList.append
//
// 두 LazyList 를 이어 붙인다. 두 번째 인자는 by-name 으로 받는 것이
// 관례 — 첫 번째 LazyList 가 무한이면 두 번째는 영영 평가되지 않아도
// 되므로 평가를 미루는 게 자연스럽다.
//
// 책 원 시그니처는 `append[A2 >: A](that: => LazyList[A2]): LazyList[A2]`.
// extension 구문으로 옮기되 시그니처의 by-name 과 상한 경계는 그대로.
//
// 시그니처
//   def append[A2 >: A](that: => LazyList[A2]): LazyList[A2]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def append[A2 >: A](that: => LazyList[A2]): LazyList[A2] = ???
