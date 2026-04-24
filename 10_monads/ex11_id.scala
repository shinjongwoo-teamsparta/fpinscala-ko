package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.17 — Id monad
//
// Id[A] 는 "아무 효과도 더하지 않는" 최소 wrapper. case class 이므로
// value 한 칸이 전부. map / flatMap 도 value 에 함수를 적용하기만 하면
// 끝이다.
//
// idMonad 는 그 자체로는 쓸모가 없어 보이지만, "Monad 가 꼭 효과를
// 동반해야 하는 건 아니다" 라는 것을 보이는 좋은 예. 후에 monad
// transformer 의 바닥 타입으로도 쓰인다.
//
// 시그니처
//   case class Id[+A](value: A):
//     def map[B](f: A => B): Id[B]
//     def flatMap[B](f: A => Id[B]): Id[B]
//
//   given idMonad: Monad[Id]
// ══════════════════════════════════════════════════════════════════

case class Id[+A](value: A):
  def map[B](f: A => B): Id[B] = ???
  def flatMap[B](f: A => Id[B]): Id[B] = ???

object Id:
  given idMonad: Monad[Id] with
    def unit[A](a: => A): Id[A] = ???
    extension [A](fa: Id[A])
      override def flatMap[B](f: A => Id[B]): Id[B] = ???
