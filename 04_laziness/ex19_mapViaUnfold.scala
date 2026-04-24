package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.13 (1/5) — LazyList.mapViaUnfold
//
// 5.11 의 unfold 로 map 을 재정의.
// 상태는 "남은 LazyList". 매 단계에서 Cons(h, t) 이면 f(h()) 와 t() 를,
// Empty 면 None 을.
//
// 시그니처
//   def mapViaUnfold[B](f: A => B): LazyList[B]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def mapViaUnfold[B](f: A => B): LazyList[B] = ???
