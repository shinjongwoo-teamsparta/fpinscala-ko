package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.5 — List.dropWhile
//
// 술어 f가 true인 동안 앞에서부터 원소를 버리고, 처음 false가 되는
// 위치부터 끝까지를 반환.
//
// 시그니처
//   def dropWhile[A](l: List[A], f: A => Boolean): List[A]
// ══════════════════════════════════════════════════════════════════

object Ex04:
  import List.*
  def dropWhile[A](l: List[A], f: A => Boolean): List[A] = 
    l match
      case Nil => Nil 
      case Cons(head, tail) => 
        if f(head) then dropWhile(tail, f)
        else l
    
      
