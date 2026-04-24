package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.13 — Foldable[Tree]
//
// Tree 는 empty 가 없기 때문에 사실은 monoid 가 아니라 "semigroup" 에
// 해당한다. 다만 foldMap 쪽은 empty 없이도 정의가 되는데, 이유는 Leaf
// 가 항상 존재해서 "비어 있는 case" 가 나올 일이 없기 때문.
//
// foldRight / foldLeft / foldMap 세 메서드 모두를 override 하는 것이
// 가장 깔끔하다.
// ══════════════════════════════════════════════════════════════════

given Foldable[Tree] with
  import Tree.{Leaf, Branch}
  extension [A](as: Tree[A])
    override def foldRight[B](acc: B)(f: (A, B) => B): B = ???
    override def foldLeft[B](acc: B)(f: (B, A) => B): B = ???
    override def foldMap[B](f: A => B)(using mb: Monoid[B]): B = ???
