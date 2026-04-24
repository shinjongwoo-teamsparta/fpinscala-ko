package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.14 — Foldable[Option]
//
// Option 의 Foldable 인스턴스는 거의 자명하다. None 은 acc 를 그대로,
// Some(a) 는 한 번만 결합하면 된다.
// ══════════════════════════════════════════════════════════════════

given Foldable[Option] with
  extension [A](as: Option[A])
    override def foldRight[B](acc: B)(f: (A, B) => B): B = ???
    override def foldLeft[B](acc: B)(f: (B, A) => B): B = ???
    override def foldMap[B](f: A => B)(using mb: Monoid[B]): B = ???
