package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.1 — Monad[Option]
//
// scala 표준 Option 에 대한 Monad instance. unit 과 flatMap 둘만 채우면
// 나머지 (map, map2, sequence, …) 는 trait Monad 기본 구현이 자동으로
// 합성해 준다. map 은 flatMap 으로 정의되므로 따로 override 하지 않는다.
//
// 시그니처
//   def unit[A](a: => A): Option[A]
//   extension [A](fa: Option[A])
//     override def flatMap[B](f: A => Option[B]): Option[B]
//
// 테스트에서는 `given` 을 요구하므로 `given optionMonad` 로 선언.
// ══════════════════════════════════════════════════════════════════

object Ex01:
  given optionMonad: Monad[Option] with
    def unit[A](a: => A): Option[A] = ???
    extension [A](fa: Option[A])
      override def flatMap[B](f: A => Option[B]): Option[B] = ???
