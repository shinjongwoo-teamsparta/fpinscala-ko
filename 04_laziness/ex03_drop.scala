package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.2 (후반부) — LazyList.drop
//
// 앞에서 n 개를 버린 나머지를 반환. take 와 달리 drop 은 버리는 원소를
// 실제로 "통과"해야 하므로 tail 을 강제한다. 그러나 tail recursive 로
// 풀면 stack overflow 없이 무한 drop 도 안전.
//
// 시그니처
//   def drop(n: Int): LazyList[A]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def drop(n: Int): LazyList[A] = ???
