package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.13 — flatMap / compose via join + map
//
// join 과 map 만 primitive 로 두고 flatMap, compose 를 다시 정의해
// 본다. 수학적으로는
//
//   flatMap f  ≡  join ∘ map f
//   f >=> g    ≡  join ∘ map g ∘ f
//
// 를 확인하는 것.
//
// 시그니처
//   def flatMapViaJoinAndMap[F[_], A, B](m: Monad[F])(fa: F[A])(f: A => F[B]): F[B]
//   def composeViaJoinAndMap[F[_], A, B, C](m: Monad[F])(f: A => F[B], g: B => F[C]): A => F[C]
// ══════════════════════════════════════════════════════════════════

object Ex10:
  def flatMapViaJoinAndMap[F[_], A, B](m: Monad[F])(fa: F[A])(f: A => F[B]): F[B] =
    ???

  def composeViaJoinAndMap[F[_], A, B, C](m: Monad[F])(f: A => F[B], g: B => F[C]): A => F[C] =
    ???
