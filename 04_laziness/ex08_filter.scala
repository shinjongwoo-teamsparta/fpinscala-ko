package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.7 (2/4) — LazyList.filter
//
// p 를 만족하는 원소만 남긴 LazyList. foldRight 로 구현.
//
// 주의: 무한 LazyList 에 filter 를 걸면 조건을 만족하는 원소를 찾을
// 때까지 tail 을 계속 강제하게 된다. 조건을 만족하는 원소가 유한한
// 간격으로 존재한다면 take(n) 으로 안전하게 쓸 수 있다.
//
// 시그니처
//   def filter(p: A => Boolean): LazyList[A]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def filter(p: A => Boolean): LazyList[A] = ???
