package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.2 (전반부) — LazyList.take
//
// 앞에서 n 개만 가져오는 LazyList. 핵심은 **지연 평가를 깨지 말 것**:
//   - tail 을 필요할 때까지 강제(force)하지 않는다.
//   - n == 0 이면 아예 원 리스트를 들여다볼 필요도 없다.
//
// 무한 LazyList 에 대해서도 take(n) 은 유한 시간에 끝나야 한다.
//
// 시그니처
//   def take(n: Int): LazyList[A]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def take(n: Int): LazyList[A] = ???
