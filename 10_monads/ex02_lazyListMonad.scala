package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.1 — Monad[LazyList]
//
// scala 표준 LazyList 에 대한 Monad instance. Option 과 마찬가지로
// unit / flatMap 만 정의한다.
//
// 시그니처
//   def unit[A](a: => A): LazyList[A]
//   extension [A](fa: LazyList[A])
//     override def flatMap[B](f: A => LazyList[B]): LazyList[B]
// ══════════════════════════════════════════════════════════════════

object Ex02:
  given lazyListMonad: Monad[LazyList] with
    def unit[A](a: => A): LazyList[A] = ???
    extension [A](fa: LazyList[A])
      override def flatMap[B](f: A => LazyList[B]): LazyList[B] = ???
