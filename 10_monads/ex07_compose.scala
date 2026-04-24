package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.7 — compose (Kleisli 합성)
//
// 두 monadic 함수 `f: A => F[B]`, `g: B => F[C]` 를 합쳐
// `A => F[C]` 로 만든다. 통상적인 함수 합성의 monadic 판.
//
// Monad 의 결합 법칙은 이 compose 의 결합 법칙으로 다시 쓸 수 있다:
//   compose(compose(f, g), h) == compose(f, compose(g, h))
//
// 시그니처
//   def compose[F[_], A, B, C](m: Monad[F])(f: A => F[B], g: B => F[C]): A => F[C]
// ══════════════════════════════════════════════════════════════════

object Ex07:
  def compose[F[_], A, B, C](m: Monad[F])(f: A => F[B], g: B => F[C]): A => F[C] =
    ???
