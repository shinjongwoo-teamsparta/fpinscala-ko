package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.18 — List.flatMap
//
// 각 원소에 A => List[B] 를 적용한 뒤 결과들을 평탄화. ex11.concat 를
// 활용할 수 있다.
//
// 시그니처
//   def flatMap[A, B](as: List[A], f: A => List[B]): List[B]
// ══════════════════════════════════════════════════════════════════

object Ex16:
  def flatMap[A, B](as: List[A], f: A => List[B]): List[B] = ???
