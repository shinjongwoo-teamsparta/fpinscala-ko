package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.8 — flatMap via compose
//
// compose 만 primitive 로 두고, flatMap 을 compose 로부터 유도한다.
// 힌트: `_: Unit => fa` 로 고정한 Kleisli 함수를 만들어 Unit 에 적용.
//
//   flatMap(fa)(f) == compose((_: Unit) => fa, f)(())
//
// 시그니처
//   def flatMapViaCompose[F[_], A, B](m: Monad[F])(fa: F[A])(f: A => F[B]): F[B]
// ══════════════════════════════════════════════════════════════════

object Ex08:
  def flatMapViaCompose[F[_], A, B](m: Monad[F])(fa: F[A])(f: A => F[B]): F[B] =
    ???
