package ko.ch12

// ══════════════════════════════════════════════════════════════════
// Exercise 13.4 — translate & unsafeRunConsole
//
// translate 는 F → G 자연변환(`fToG`) 을 받아, 해석하지 않고 타입만 바꾼
// Free[G, A] 를 돌려준다. 이미 채워진 `runFree` 를 활용하면 한 줄로 끝
// 난다 — runFree 의 계약을 따져 보면 왜 그런지 알 수 있다.
//
// 시그니처 (_free.scala 의 `def translate` 가 이 함수로 forwarding):
//
//   def translate[F[_], G[_], A](fa: Free[F, A])(fToG: [x] => F[x] => G[x]): Free[G, A]
//
// 힌트:
//   - runFree 는 `using Monad[G]` 를 요구한다. 우리는 결과 G 에 대한
//     Monad 가 "Free[G, _]" 의 Monad (이미 주어진 given freeMonad) 임을
//     이용할 수 있다.
//   - 자연변환은 `[x] => (fx: F[x]) => Free.Suspend(fToG(fx))` 로 감싸면
//     된다.
//
// ───────────────────────────────────────────────────────────────────
// 같은 exercise 의 파트 B: unsafeRunConsole
//
// `Free[Console, A]` 를 실제로 돌리는 사이드-이펙트 인터프리터.
// 직접 `runFree([x] => _.toThunk)` 만 부르면 Function0 의 flatMap 이
// 스택-세이프하지 않아 `forever` 같은 무한 프로그램에서 터진다. 이를
// 해결하려면:
//
//   1) translate 로 `Free[Console, A]` 를 `Free[Function0, A]` 로 바꾸고
//   2) 이미 스택-세이프한 `runTrampoline` 으로 소비한다.
//
// 이렇게 짜면 Console → Function0 의 변환만 자연변환으로 정의해 주면
// 끝 — 사이드이펙트는 runTrampoline 이 flush 한다.
// ══════════════════════════════════════════════════════════════════

object Ex04:

  def translate[F[_], G[_], A](
      fa: Free[F, A]
  )(fToG: [x] => F[x] => G[x]): Free[G, A] =
    ???

  def unsafeRunConsole[A](fa: Free[Console, A]): A =
    ???
