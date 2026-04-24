package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.3 — LazyList.takeWhile
//
// p 가 true 인 동안의 접두 부분을 LazyList 로 반환. 처음으로 p(x) 가
// false 인 x 를 만나면 그 자리에서 Empty.
//
// 지연성 유지: 조건을 만족하지 않는 원소를 만났을 때 뒤는 아예 강제
// 하지 말 것. 무한 LazyList 에 takeWhile 을 걸어도 유한 접두만 요구
// 된다면 끝나야 한다.
//
// 시그니처
//   def takeWhile(p: A => Boolean): LazyList[A]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def takeWhile(p: A => Boolean): LazyList[A] = ???
