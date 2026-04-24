package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.3 — List.setHead
//
// 리스트의 첫 원소를 주어진 값으로 교체.
// 빈 리스트면 예외.
//
// 시그니처
//   def setHead[A](l: List[A], h: A): List[A]
// ══════════════════════════════════════════════════════════════════

object Ex02:
  import List.*

  def setHead[A](l: List[A], h: A): List[A] = 
    l match
      case Nil => sys.error("list is empty")
      case Cons(_,tail) => Cons(h,tail)

