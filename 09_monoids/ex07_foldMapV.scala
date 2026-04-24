package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.7 — IndexedSeq 에 대한 foldMap (이분 분할)
//
// 일반 foldMap 과 달리 IndexedSeq 는 O(1) 분할이 가능하다. 이를 이용해
// 좌·우를 절반씩 나눠 각각 foldMapV 를 재귀 호출한 뒤 m.combine 으로
// 합치는 "balanced fold" 를 구현한다. monoid 의 결합 법칙 덕분에 분할
// 순서가 결과에 영향을 주지 않는다는 점이 핵심.
//
// 시그니처
//   def foldMapV[A, B](as: IndexedSeq[A], m: Monoid[B])(f: A => B): B
//
// 힌트 : 빈 시퀀스/단일 원소는 base case. 그 외에는 splitAt(length / 2).
// ══════════════════════════════════════════════════════════════════

object Ex07:
  def foldMapV[A, B](as: IndexedSeq[A], m: Monoid[B])(f: A => B): B = ???
