package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.4 — List.drop
//
// 리스트 앞에서 n개 원소를 제거. n이 리스트 길이보다 크면 Nil.
// n이 0 이하면 원본 그대로.
//
// 시그니처
//   def drop[A](l: List[A], n: Int): List[A]
// ══════════════════════════════════════════════════════════════════

object Ex03:
  import List.*

  def drop[A](l: List[A], n: Int): List[A] =
    if n <= 0 then l
    else l match
      case Nil        => Nil
      case Cons(_, t) => drop(t, n - 1)
