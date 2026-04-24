package ko.ch03

// ══════════════════════════════════════════════════════════════════
// Exercise 4.4 — Option.sequence
//
// Option 들의 리스트를 "리스트의 Option" 으로 뒤집는다. 원소 중
// 하나라도 None 이면 전체는 None, 전부 Some 이면 각 값을 뽑아 모아
// Some(List(...)).
//
// 여기서는 scala 표준 List 를 그대로 사용한다 (`scala.List`).
//
// 시그니처
//   def sequence[A](as: List[Option[A]]): Option[List[A]]
// ══════════════════════════════════════════════════════════════════

object Ex04:
  def sequence[A](as: List[Option[A]]): Option[List[A]] = ???
