package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.9 — LazyList.from
//
// n 부터 시작해 1 씩 증가하는 무한 정수 LazyList.
//
//   from(3).take(4).toList == List(3, 4, 5, 6)
//
// 시그니처
//   def from(n: Int): LazyList[Int]
// ══════════════════════════════════════════════════════════════════

extension (ll: LazyList.type)
  def from(n: Int): LazyList[Int] = ???
