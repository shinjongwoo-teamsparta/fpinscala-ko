package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.12 (4/4) — LazyList.onesViaUnfold
//
// 5.11 의 unfold 로 ones 를 재정의. continuallyViaUnfold(1) 로 표현
// 해도 좋고 직접 unfold 를 써도 좋다.
//
// 시그니처
//   def onesViaUnfold: LazyList[Int]
// ══════════════════════════════════════════════════════════════════

extension (ll: LazyList.type)
  def onesViaUnfold: LazyList[Int] = ???
