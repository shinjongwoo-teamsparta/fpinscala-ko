package ko.ch12

// ══════════════════════════════════════════════════════════════════
// Exercise 13.3 — generic run : Free[F, A] → F[A]
//
// Monad[F] 만 요구하는 가장 일반적인 인터프리터. `runTrampoline` 이
// Function0 에 특화된 버전이라면, `run` 은 "F 가 Monad 라는 사실만"
// 을 써서 모든 F 에 대해 동작한다.
//
// 시그니처 (_free.scala 의 `def run(using F: Monad[F])` 가 이 함수로
// forwarding):
//
//   def run[F[_], A](fa: Free[F, A])(using F: Monad[F]): F[A]
//
// 힌트 — 반드시 `fa.step` 을 먼저 호출해 정규화 해 둬야, 패턴 매칭이
// 세 케이스로 닫힌다:
//
//   case Return(a)              → F.unit(a)
//   case Suspend(fa)            → fa
//   case FlatMap(Suspend(fa),f) → fa.flatMap(a => f(a).run)
//   case FlatMap(_, _)          → 정규화가 이 경우를 지우므로 도달 불가.
//
// 책 본문의 인터프리터를 그대로 옮기면 된다. Monad 의 extension 을 쓰려면
// scope 에 `given F: Monad[F]` 가 있어야 한다는 점 주의 — 여기서는 `using`
// 으로 들어온다.
// ══════════════════════════════════════════════════════════════════

object Ex03:

  def run[F[_], A](fa: Free[F, A])(using F: Monad[F]): F[A] =
    ???
