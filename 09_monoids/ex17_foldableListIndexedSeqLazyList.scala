package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.12 — Foldable 인스턴스 3종 : List / IndexedSeq / LazyList
//
// 세 표준 컬렉션에 대한 Foldable 인스턴스를 한꺼번에 정의. 각 타입의
// 내장 foldLeft / foldRight 를 그대로 위임하면 충분하다. IndexedSeq 는
// 책의 논의 흐름상 foldMap 을 balanced fold(ex07 의 foldMapV) 로 override
// 하는 것이 유용하다.
//
// 정의는 모두 top-level given. 테스트에서는 `summon[Foldable[List]]` 형태로
// 가져가 쓴다.
// ══════════════════════════════════════════════════════════════════

given Foldable[List] with
  extension [A](as: List[A])
    override def foldRight[B](acc: B)(f: (A, B) => B): B = ???
    override def foldLeft[B](acc: B)(f: (B, A) => B): B = ???
    override def toList: List[A] = ???

given Foldable[IndexedSeq] with
  extension [A](as: IndexedSeq[A])
    override def foldRight[B](acc: B)(f: (A, B) => B): B = ???
    override def foldLeft[B](acc: B)(f: (B, A) => B): B = ???
    override def foldMap[B](f: A => B)(using mb: Monoid[B]): B = ???

given Foldable[LazyList] with
  extension [A](as: LazyList[A])
    override def foldRight[B](acc: B)(f: (A, B) => B): B = ???
    override def foldLeft[B](acc: B)(f: (B, A) => B): B = ???
