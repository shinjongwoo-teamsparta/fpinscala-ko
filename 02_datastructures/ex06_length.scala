package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.8 — List.length (via foldRight)
//
// _list.scala 의 `List.foldRight` 를 사용해 리스트 길이를 계산.
//
// 시그니처
//   def length[A](l: List[A]): Int
// ══════════════════════════════════════════════════════════════════

object Ex06:
  import List.*
  def length[A](l: List[A]): Int = 
    // l match
    //   case Nil => 0
    //   case Cons(x,xs) => 1 + length(xs)
    
    // l.foldRight(0)((_,b)=>b+1)
    List.foldRight(l, 0, (_, b) => b + 1)
