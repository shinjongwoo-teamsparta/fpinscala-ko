package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.3 — sequence, traverse
//
// Monad trait 의 두 combinator. 내부 트릭은 "List 의 foldRight + map2"
// 두 줄이면 끝. sequence 는 traverse 의 특수 케이스 (f = identity) 로도
// 쓸 수 있지만 여기서는 독립적으로 구현해 본다.
//
// ⚠ 이 파일은 `Monad` trait 의 `sequence` / `traverse` default impl 이
// 위임하는 "실구현" 자리. 호출 경로는
//     monad.sequence(fas)  →  Ex04.sequence(monad)(fas)
//
// 시그니처
//   def sequence[F[_], A](m: Monad[F])(fas: List[F[A]]): F[List[A]]
//   def traverse[F[_], A, B](m: Monad[F])(as: List[A])(f: A => F[B]): F[List[B]]
// ══════════════════════════════════════════════════════════════════

object Ex04:
  def sequence[F[_], A](m: Monad[F])(fas: List[F[A]]): F[List[A]] =
    ???

  def traverse[F[_], A, B](m: Monad[F])(as: List[A])(f: A => F[B]): F[List[B]] =
    ???
