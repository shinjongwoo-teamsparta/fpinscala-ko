package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.5 — foldMap
//
// 각 원소를 먼저 A => B 로 변환한 뒤, Monoid[B] 로 누적한다.
// combineAll 과 달리 원소 자체가 monoid 일 필요가 없다.
//
// 시그니처
//   def foldMap[A, B](as: List[A], m: Monoid[B])(f: A => B): B
//
// 힌트 : map 을 명시적으로 호출할 필요 없이 단 한 번의 fold 로도 된다.
// ══════════════════════════════════════════════════════════════════

object Ex05:
  def foldMap[A, B](as: List[A], m: Monoid[B])(f: A => B): B = ???
