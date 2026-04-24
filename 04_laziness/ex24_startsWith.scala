package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.14 — LazyList.startsWith
//
// this 의 접두가 prefix 와 같은지 검사. prefix 가 빈 LazyList 이면 true.
// this 가 prefix 보다 짧으면 false.
//
// 힌트 (책): zipAll 로 짝을 맞추고, prefix 가 끝나는 지점까지만 가져온
// 뒤(takeWhile), 모든 쌍이 "두 쪽 값이 같은지" 를 forAll 로 검사하면
// 깔끔하다.
//
// 시그니처
//   def startsWith[B](prefix: LazyList[B]): Boolean
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def startsWith[B](prefix: LazyList[B]): Boolean = ???
