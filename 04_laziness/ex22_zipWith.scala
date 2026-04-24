package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.13 (4/5) — LazyList.zipWith
//
// 두 LazyList 를 쌍으로 묶어 f 로 결합. 한쪽이 먼저 소진되면 거기서 끝.
// 5.11 의 unfold 로 구현. 상태는 (this, that).
//
//   LazyList(1,2,3).zipWith(LazyList(10,20))(_+_).toList == List(11, 22)
//
// 시그니처
//   def zipWith[B, C](that: LazyList[B])(f: (A, B) => C): LazyList[C]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def zipWith[B, C](that: LazyList[B])(f: (A, B) => C): LazyList[C] = ???
