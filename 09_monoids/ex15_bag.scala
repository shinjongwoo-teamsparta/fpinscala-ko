package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.18 — bag : 다중집합 (원소 → 등장 횟수)
//
// IndexedSeq[A] 를 받아 각 원소가 몇 번 나타났는지 세는 Map[A, Int]
// 을 돌려준다. mapMergeMonoid[A, Int] + intAddition 위에 foldMapV 를
// 얹는 한 줄짜리 구현이 나온다.
//
// 시그니처
//   def bag[A](as: IndexedSeq[A]): Map[A, Int]
//
// 힌트 : 각 원소 a 를 Map(a -> 1) 로 들어올린 뒤, foldMapV 로 합치기.
//       mapMergeMonoid 는 ex14, intAddition 은 ex01 에서.
// ══════════════════════════════════════════════════════════════════

object Ex15:
  def bag[A](as: IndexedSeq[A]): Map[A, Int] = ???
