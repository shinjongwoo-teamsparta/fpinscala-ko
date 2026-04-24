package ko.ch02

import scala.annotation.tailrec

// ══════════════════════════════════════════════════════════════════
// Exercise 3.9 — List.foldLeft
//
// 꼬리재귀(@annotation.tailrec) 로 구현. foldRight 는 리스트가 길면
// 스택을 소진시키지만 foldLeft 는 스택 안전해야 한다.
//
// 시그니처
//   def foldLeft[A, B](l: List[A], acc: B, f: (B, A) => B): B
// ══════════════════════════════════════════════════════════════════

object Ex07:
  import List.*

  @tailrec
  def foldLeft[A, B](l: List[A], acc: B, f: (B, A) => B): B = 
    l match
      case Cons(x,xs) => foldLeft(xs,f(acc,x),f) 
      case Nil => acc
    
