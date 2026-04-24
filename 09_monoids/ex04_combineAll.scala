package ko.ch09

// ══════════════════════════════════════════════════════════════════
// combineAll — monoid 를 이용해 리스트 전체를 하나로 접는다.
//
// 책은 이 함수를 예제로 보여주지만, 직접 작성해 보면 fold 와
// monoid 가 어떻게 맞물리는지가 뚜렷해진다.
//
// 시그니처
//   def combineAll[A](as: List[A], m: Monoid[A]): A
//
// 힌트 : m.empty 를 초기값으로, m.combine 을 결합 함수로 하는 fold 한 번.
// ══════════════════════════════════════════════════════════════════

object Ex04:
  def combineAll[A](as: List[A], m: Monoid[A]): A = ???
