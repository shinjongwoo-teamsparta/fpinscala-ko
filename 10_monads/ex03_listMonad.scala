package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.1 — Monad[List]
//
// scala 표준 List 에 대한 Monad instance.
//
// 시그니처
//   def unit[A](a: => A): List[A]
//   extension [A](fa: List[A])
//     override def flatMap[B](f: A => List[B]): List[B]
// ══════════════════════════════════════════════════════════════════

object Ex03:
  given listMonad: Monad[List] with
    def unit[A](a: => A): List[A] = ???
    extension [A](fa: List[A])
      override def flatMap[B](f: A => List[B]): List[B] = ???
