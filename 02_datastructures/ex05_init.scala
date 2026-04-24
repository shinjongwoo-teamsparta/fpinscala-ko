package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.6 — List.init
//
// 리스트의 마지막 원소를 뺀 앞부분을 반환. 빈 리스트는 예외.
//
// 참고
//   * tail 과 달리 init 은 상수 시간에 구현할 수 없다. 왜 그런지 잠깐
//     생각해 보자 — 불변 linked list 에서 마지막을 잘라 내려면 앞에서부터
//     새 Cons 체인을 쌓아야 한다.
//
// 시그니처
//   def init[A](l: List[A]): List[A]
// ══════════════════════════════════════════════════════════════════

object Ex05:
  import List.*

  def init[A](l: List[A]): List[A] =
    l match
      case Nil => sys.error("list is empty")
      case Cons(x, Nil) => Nil
      case Cons(x, xs) => Cons(x, init(xs))
    
