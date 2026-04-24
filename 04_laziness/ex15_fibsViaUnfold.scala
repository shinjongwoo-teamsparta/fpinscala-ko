package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.12 (1/4) — LazyList.fibsViaUnfold
//
// 5.11 의 unfold 를 이용해 피보나치 수열을 재정의.
// 상태는 (현재, 다음) 쌍.
//
// 시그니처
//   def fibsViaUnfold: LazyList[Int]
// ══════════════════════════════════════════════════════════════════

extension (ll: LazyList.type)
  def fibsViaUnfold: LazyList[Int] = ???
