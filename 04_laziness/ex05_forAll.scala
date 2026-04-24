package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.4 — LazyList.forAll
//
// 모든 원소가 p 를 만족하는지 검사. 반례를 만나는 즉시 false 를 반환
// 해야 한다 — 뒤쪽을 더 강제하지 않도록 단락 평가(short-circuit)가
// 되어야 한다.
//
// 힌트: foldRight 를 이용하면 `&&` 의 우측이 by-name 이라는 점을 그대로
// 살려서 자연스럽게 단락 평가가 된다.
//
// 시그니처
//   def forAll(p: A => Boolean): Boolean
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def forAll(p: A => Boolean): Boolean = ???
