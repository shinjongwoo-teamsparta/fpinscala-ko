package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.11 — List.reverse
//
// 리스트 뒤집기. fold 를 활용하면 간결하다.
//
// 시그니처
//   def reverse[A](l: List[A]): List[A]
// ══════════════════════════════════════════════════════════════════

object Ex09:
  import List.*
  def reverse[A](l: List[A]): List[A] = 
    foldLeft(l, Nil, (x, acc:List[A])=> Cons(x,acc))
    foldLeft(l, Nil:List[A], (x, acc)=> Cons(x,acc))
    foldLeft(l, Nil:List[A], Cons(_,_))
