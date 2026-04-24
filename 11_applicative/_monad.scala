package ko.ch11

// ══════════════════════════════════════════════════════════════════
// 11장 공용 추상 — Monad (Applicative 의 subtype)
//
// `trait Monad[F]` 는 `flatMap` 과 `unit` 으로 Applicative 의 `map` / `map2`
// / `apply` 를 override 해 준다. 책 12.1 장 후반부에서 Applicative ⊂ Monad
// 관계를 명시한다.
//
// `composeM` 은 12.20 exercise 로, 두 Monad 를 합성하는 Monad 를 구성한다.
// 일반적인 Monad 합성은 성립하지 않지만, 하나가 Traverse 이면 된다는 것을
// 증명하는 문제. trait 본체는 `???` 이고 학습자는 `ex18_composeM.scala`
// 에 자기 판본을 둔다.
// ══════════════════════════════════════════════════════════════════

trait Monad[F[_]] extends Applicative[F]:
  extension [A](fa: F[A])
    def flatMap[B](f: A => F[B]): F[B] =
      fa.map(f).join

    override def map[B](f: A => B): F[B] =
      fa.flatMap(a => unit(f(a)))

    override def map2[B, C](fb: F[B])(f: (A, B) => C): F[C] =
      fa.flatMap(a => fb.map(b => f(a, b)))

  override def apply[A, B](ff: F[A => B])(fa: F[A]): F[B] =
    ff.flatMap(f => fa.map(f))

  def compose[A, B, C](f: A => F[B], g: B => F[C]): A => F[C] =
    a => f(a).flatMap(g)

  extension [A](ffa: F[F[A]])
    def join: F[A] = ffa.flatMap(identity)
