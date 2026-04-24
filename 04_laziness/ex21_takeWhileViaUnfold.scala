package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.13 (3/5) — LazyList.takeWhileViaUnfold
//
// 5.11 의 unfold 로 takeWhile 을 재정의.
// 상태는 "남은 LazyList". Cons 의 head 가 p 를 만족하지 않으면 None.
//
// 시그니처
//   def takeWhileViaUnfold(p: A => Boolean): LazyList[A]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def takeWhileViaUnfold(p: A => Boolean): LazyList[A] = ???
