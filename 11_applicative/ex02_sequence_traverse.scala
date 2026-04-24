package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.1 — Applicative 기본 콤비네이터
//
// `unit + map2` 만으로 다음을 구현한다.
//
//   def sequence[F[_], A](F: Applicative[F])(fas: List[F[A]]): F[List[A]]
//   def traverse[F[_], A, B](F: Applicative[F])(as: List[A])(f: A => F[B]): F[List[B]]
//   def replicateM[F[_], A](F: Applicative[F])(n: Int, fa: F[A]): F[List[A]]
//   def product[F[_], A, B](F: Applicative[F])(fa: F[A], fb: F[B]): F[(A, B)]
//
// 힌트:
//   · traverse 는 `as.foldRight(F.unit(List())) { (a, acc) =>
//       f(a).map2(acc)(_ :: _) }`
//   · sequence 는 traverse(fas)(identity)
//   · replicateM 은 sequence(List.fill(n)(fa))
//   · product 는 map2 로 쌍 만들기
//
// replicateM 의 의미(참고): Monad 에서는 "n 번 실행" 이지만 Applicative
// 에서는 "n 번 독립적으로 평가". Option 이면 n 개 모두 Some 이어야 Some.
// ══════════════════════════════════════════════════════════════════

object Ex02:

  def sequence[F[_], A](F: Applicative[F])(fas: List[F[A]]): F[List[A]] =
    ???

  def traverse[F[_], A, B](F: Applicative[F])(as: List[A])(f: A => F[B]): F[List[B]] =
    ???

  def replicateM[F[_], A](F: Applicative[F])(n: Int, fa: F[A]): F[List[A]] =
    ???

  def product[F[_], A, B](F: Applicative[F])(fa: F[A], fb: F[B]): F[(A, B)] =
    ???
