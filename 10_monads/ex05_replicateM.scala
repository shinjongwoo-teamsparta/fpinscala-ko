package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.4 — replicateM
//
// 같은 monadic action fa 를 n 번 "반복" 해 F[List[A]] 로 모은다.
//
//   replicateM(3, Some(1)) == Some(List(1, 1, 1))
//   replicateM(3, List(1, 2)) == 2^3 = 8 개의 List[Int]
//
// 재귀로 풀어도 되고 `sequence(List.fill(n)(fa))` 로 풀어도 된다.
//
// 시그니처
//   def replicateM[F[_], A](m: Monad[F])(n: Int, fa: F[A]): F[List[A]]
// ══════════════════════════════════════════════════════════════════

object Ex05:
  def replicateM[F[_], A](m: Monad[F])(n: Int, fa: F[A]): F[List[A]] =
    ???
