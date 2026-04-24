package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.2 — List.tail
//
// 리스트의 첫 원소를 제거한 나머지를 반환.
// 빈 리스트에 대해서는 예외(sys.error)를 던져도 된다.
//
// 시그니처
//   def tail[A](l: List[A]): List[A]
// ══════════════════════════════════════════════════════════════════

object Ex01:
  import List.*

  def tail[A](l: List[A]): List[A] =
    l match
      case Nil => sys.error("tail of empty list")
      case Cons(_, t) => t

