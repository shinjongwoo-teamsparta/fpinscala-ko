package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.12 (2/4) — LazyList.fromViaUnfold
//
// 5.11 의 unfold 를 이용해 from 을 재정의.
// 상태는 현재 정수. 다음 상태는 +1.
//
// 시그니처
//   def fromViaUnfold(n: Int): LazyList[Int]
// ══════════════════════════════════════════════════════════════════

extension (ll: LazyList.type)
  def fromViaUnfold(n: Int): LazyList[Int] = ???
