package ko.ch12

// ══════════════════════════════════════════════════════════════════
// Exercise 13.1 — Free 는 어떤 F[_] 에 대해서도 Monad 이다
//
// 책 13.4.1 절에서 Free 를 정의하면서 처음으로 던지는 연습문제.
// "자유 모나드" 라는 이름이 붙은 이유 — Free 는 F 에 어떤 법칙도
// 강요하지 않고, 오직 자기 자신의 구조만으로 unit / flatMap 을
// 만족시킨다.
//
// 시그니처 (_free.scala 에서 `object Free` 안의 `given freeMonad` 가
// 이 두 메서드로 forwarding 된다):
//
//   def freeMonadUnit[F[_], A](a: => A): Free[F, A]
//   extension [F[_], A](fa: Free[F, A])
//     def freeMonadFlatMap[B](f: A => Free[F, B]): Free[F, B]
//
// 힌트:
//   - `Free.Return` 이 곧 unit.
//   - `flatMap` 은 즉시 해석하지 않는다. `Free.FlatMap(fa, f)` 그대로.
//     실제 해석은 인터프리터(ex02..ex04) 가 맡는다.
// ══════════════════════════════════════════════════════════════════

object Ex01:

  def freeMonadUnit[F[_], A](a: => A): Free[F, A] =
    ???

  def freeMonadFlatMap[F[_], A, B](fa: Free[F, A])(f: A => Free[F, B]): Free[F, B] =
    ???
