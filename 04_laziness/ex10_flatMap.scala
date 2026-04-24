package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.7 (4/4) — LazyList.flatMap
//
// 각 원소에 f 를 적용해서 나온 LazyList 들을 이어 붙인 평탄화 결과.
// foldRight + append 조합으로 자연스럽게 지연 평가가 유지된다.
//
// 시그니처
//   def flatMap[B](f: A => LazyList[B]): LazyList[B]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def flatMap[B](f: A => LazyList[B]): LazyList[B] = ???
