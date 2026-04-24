package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.21 — List.zipWith
//
// addPairwise 를 두 타입 A, B 위에서 결합 함수 f를 받는 일반형으로
// 승격.
//
// 시그니처
//   def zipWith[A, B, C](a: List[A], b: List[B], f: (A, B) => C): List[C]
// ══════════════════════════════════════════════════════════════════

object Ex19:
  def zipWith[A, B, C](a: List[A], b: List[B], f: (A, B) => C): List[C] = ???
