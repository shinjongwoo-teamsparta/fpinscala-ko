package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.12 (3/4) — LazyList.continuallyViaUnfold
//
// 5.11 의 unfold 를 이용해 continually 를 재정의.
// 상태는 의미가 없으므로 Unit 이어도 된다.
//
// 시그니처
//   def continuallyViaUnfold[A](a: A): LazyList[A]
// ══════════════════════════════════════════════════════════════════

extension (ll: LazyList.type)
  def continuallyViaUnfold[A](a: A): LazyList[A] = ???
