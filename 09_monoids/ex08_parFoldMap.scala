package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.8 — monoid 를 Par 로 들어올리기 + 병렬 foldMap
//
// 임의의 Monoid[A] 를 받아 Par[A] 위에서 동작하는 Monoid[Par[A]] 를
// 반환한다. combine 은 두 Par 를 map2 로 합친 것.
//
// parFoldMap 은 IndexedSeq 를 병렬로 f 로 매핑하고, 그 결과를 병렬
// foldMap (ex07 의 balanced fold 를 Par 레벨에서) 으로 합친다.
//
// 시그니처
//   def par[A](m: Monoid[A]): Monoid[Par[A]]
//   def parFoldMap[A, B](as: IndexedSeq[A], m: Monoid[B])(f: A => B): Par[B]
//
// 힌트 : par(m) 의 combine 은 Par 의 map2 사용. parFoldMap 은 Par.parMap 으로
//       IndexedSeq[A] => Par[IndexedSeq[B]] 를 만든 뒤 flatMap 안에서
//       foldMapV(_, par(m))(Par.lazyUnit(_)) 호출.
// ══════════════════════════════════════════════════════════════════

object Ex08:
  def par[A](m: Monoid[A]): Monoid[Par[A]] = ???

  def parFoldMap[A, B](as: IndexedSeq[A], m: Monoid[B])(f: A => B): Par[B] = ???
