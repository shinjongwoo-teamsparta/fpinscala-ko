package ko.ch03

// ══════════════════════════════════════════════════════════════════
// Exercise 4.3 — Option.map2
//
// 두 Option 을 이항 함수로 결합. 어느 한쪽이라도 None 이면 전체는
// None. 둘 다 Some 이면 f 적용 후 Some.
//
// 힌트: ex01 에서 정의한 flatMap + map 으로 간결하게.
//
// 시그니처
//   def map2[A, B, C](a: Option[A], b: Option[B])(f: (A, B) => C): Option[C]
// ══════════════════════════════════════════════════════════════════

object Ex03:
  def map2[A, B, C](a: Option[A], b: Option[B])(f: (A, B) => C): Option[C] = ???
