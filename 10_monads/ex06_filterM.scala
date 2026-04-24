package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.6 — filterM
//
// 일반 filter 는 `A => Boolean` 을 쓰지만, filterM 은 `A => F[Boolean]`
// 을 받는다. 즉 "원소 채택 여부" 자체가 monadic effect 로 감싸여 있다.
//
//   filterM(Option)(xs)(x => Some(x % 2 == 0)) == Some(xs.filter(_ % 2 == 0))
//   filterM(List)(xs)(_ => List(true, false)) == xs 의 모든 부분집합
//
// 전형적으로 List 의 foldRight + flatMap/map2 로 구성한다.
//
// 시그니처
//   def filterM[F[_], A](m: Monad[F])(as: List[A])(f: A => F[Boolean]): F[List[A]]
// ══════════════════════════════════════════════════════════════════

object Ex06:
  def filterM[F[_], A](m: Monad[F])(as: List[A])(f: A => F[Boolean]): F[List[A]] =
    ???
