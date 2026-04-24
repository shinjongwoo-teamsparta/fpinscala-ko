package ko.ch03

// ══════════════════════════════════════════════════════════════════
// Exercise 4.5 — Option.traverse
//
// 리스트의 각 원소에 f : A => Option[B] 를 적용한 결과들을 모아
// Option[List[B]] 로. 하나라도 None 이면 전체 None.
//
// 힌트
// - sequence(as.map(f)) 로 정의할 수도 있지만 리스트를 두 번 순회하게
//   된다. map2 를 써서 단일 순회로 만드는 편이 보통 깔끔하다.
//
// 시그니처
//   def traverse[A, B](as: List[A])(f: A => Option[B]): Option[List[B]]
// ══════════════════════════════════════════════════════════════════

object Ex05:
  def traverse[A, B](as: List[A])(f: A => Option[B]): Option[List[B]] = ???
