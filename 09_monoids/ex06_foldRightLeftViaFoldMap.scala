package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.6 — foldRight, foldLeft 를 foldMap 만으로 표현
//
// foldRight 의 f: (A, B) => B 를 커리하면 A => (B => B) 가 된다.
// B => B 는 endoMonoid 로 결합 가능. 따라서 foldMap 에 endoMonoid 를
// 넘기면 "B 를 B 로 보내는 함수들의 합성" 이라는 하나의 B 값을 얻고,
// 마지막에 acc 에 적용하면 foldRight 의 결과가 된다.
//
// foldLeft 는 비슷한 아이디어지만 합성 방향(dual)과 인자 순서가 뒤집힌다.
//
// 시그니처
//   def foldRight[A, B](as: List[A])(acc: B)(f: (A, B) => B): B
//   def foldLeft[A, B](as: List[A])(acc: B)(f: (B, A) => B): B
//
// 힌트 : ex05 의 foldMap 과 ex03 의 endoMonoid, _monoid.scala 의 dual 을
//       조합. endoMonoid 가 f compose g 인지 f andThen g 인지에 따라
//       어느 쪽에 dual 을 씌울지가 결정된다.
// ══════════════════════════════════════════════════════════════════

object Ex06:
  def foldRight[A, B](as: List[A])(acc: B)(f: (A, B) => B): B = ???

  def foldLeft[A, B](as: List[A])(acc: B)(f: (B, A) => B): B = ???
