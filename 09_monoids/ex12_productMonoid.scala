package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.16 — 두 monoid 의 곱(product)
//
// Monoid[A] 와 Monoid[B] 가 주어지면 (A, B) 쌍도 monoid 가 된다:
// 성분별로 combine, 항등원은 (empty_A, empty_B).
//
// given 인스턴스로 정의한다. 책은 `given productMonoid[A, B](using
// ma: Monoid[A], mb: Monoid[B]): Monoid[(A, B)] with ...` 형태.
//
// ══════════════════════════════════════════════════════════════════

object Ex12:
  given productMonoid[A, B](using ma: Monoid[A], mb: Monoid[B]): Monoid[(A, B)] with
    def combine(x: (A, B), y: (A, B)): (A, B) = ???
    val empty: (A, B) = ???
