package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.3 — map3, map4
//
// `apply` 와 `unit` 만으로 3, 4 인자 버전의 map 을 짠다. 핵심 아이디어는
// "curried 함수를 unit 으로 올린 뒤 apply 를 n 번".
//
//   unit(f.curried)  :  F[A => B => C => D]
//   .apply(fa)       :  F[B => C => D]
//   .apply(fb)       :  F[C => D]
//   .apply(fc)       :  F[D]
//
//   def map3[F[_], A, B, C, D](F: Applicative[F])
//       (fa: F[A], fb: F[B], fc: F[C])(f: (A, B, C) => D): F[D]
//
//   def map4[F[_], A, B, C, D, E](F: Applicative[F])
//       (fa: F[A], fb: F[B], fc: F[C], fd: F[D])(f: (A, B, C, D) => E): F[E]
// ══════════════════════════════════════════════════════════════════

object Ex03:

  def map3[F[_], A, B, C, D](F: Applicative[F])(
    fa: F[A], fb: F[B], fc: F[C]
  )(f: (A, B, C) => D): F[D] =
    ???

  def map4[F[_], A, B, C, D, E](F: Applicative[F])(
    fa: F[A], fb: F[B], fc: F[C], fd: F[D]
  )(f: (A, B, C, D) => E): F[E] =
    ???
