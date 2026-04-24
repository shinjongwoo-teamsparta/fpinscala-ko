package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.2 — apply / map2 의 동치성
//
// Applicative 의 두 기본 연산은 `unit` 과 `map2` 로도, `unit` 과 `apply`
// 로도 정의할 수 있다. 그 동치성을 직접 확인해 본다.
//
//   (1) apply 를 map2 와 unit 만으로:
//       def apply[F[_], A, B](F: Applicative[F])(fab: F[A => B])(fa: F[A]): F[B]
//
//       힌트: `fab.map2(fa)((f, a) => f(a))`
//
//   (2) map2 를 apply 와 unit 만으로:
//       def map2[F[_], A, B, C](F: Applicative[F])(fa: F[A], fb: F[B])(f: (A, B) => C): F[C]
//
//       힌트: `f.curried` 를 unit 으로 올린 뒤 apply 두 번.
//
// 테스트는 Option (Monad) 을 구체 인스턴스로 써서 두 방향을 모두 검증.
// ══════════════════════════════════════════════════════════════════

object Ex01:

  def apply[F[_], A, B](F: Applicative[F])(fab: F[A => B])(fa: F[A]): F[B] =
    ???

  def map2[F[_], A, B, C](F: Applicative[F])(fa: F[A], fb: F[B])(f: (A, B) => C): F[C] =
    ???
