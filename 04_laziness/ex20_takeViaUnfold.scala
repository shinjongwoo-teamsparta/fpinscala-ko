package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.13 (2/5) — LazyList.takeViaUnfold
//
// 5.11 의 unfold 로 take 를 재정의.
// 상태는 (남은 LazyList, 남은 개수).
//
// 시그니처
//   def takeViaUnfold(n: Int): LazyList[A]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def takeViaUnfold(n: Int): LazyList[A] = ???
