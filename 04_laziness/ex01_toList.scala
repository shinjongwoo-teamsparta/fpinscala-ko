package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.1 — LazyList.toList
//
// LazyList 를 강제로 전부 평가해서 scala.List 로 변환.
// 무한 리스트에 호출하면 당연히 끝나지 않는다(호출자 책임).
//
// ※ 주의: 재귀가 스택 프레임을 쌓지 않도록 tail-recursive 변형으로
// 짜는 게 정석. 순진한 재귀도 동작은 하지만 긴 리스트에 stack overflow.
//
// 시그니처
//   def toList: List[A]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def toList: List[A] = ???
