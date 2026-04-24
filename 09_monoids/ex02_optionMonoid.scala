package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.2 — Option[A] 에 대한 monoid
//
// 두 Option 을 결합하는 방식에는 여러 선택지가 있다. 가장 자연스러운
// 한 가지는 "앞의 것이 있으면 앞의 것, 없으면 뒤의 것" — 즉 orElse.
// 이 구현이 결합 법칙과 항등 법칙(empty = None)을 모두 만족함을
// 확인해 보라.
//
// 참고 : 이렇게 정의한 optionMonoid 를 dual 로 뒤집으면 "뒤의 것 우선"
//       인 또 다른 monoid 가 나온다. 두 인스턴스는 동치가 아니다.
//
// 시그니처
//   def optionMonoid[A]: Monoid[Option[A]]
// ══════════════════════════════════════════════════════════════════

object Ex02:
  def optionMonoid[A]: Monoid[Option[A]] = ???
