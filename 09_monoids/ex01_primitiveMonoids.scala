package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.1 — 기본 수치 / 불리언 monoid 네 개
//
// intAddition      : (+) 와 0
// intMultiplication: (*) 와 1
// booleanOr        : (||) 와 false
// booleanAnd       : (&&) 와 true
//
// 각각 결합 법칙과 항등 법칙을 만족해야 한다.
// ══════════════════════════════════════════════════════════════════

object Ex01:
  lazy val intAddition: Monoid[Int] = ???

  lazy val intMultiplication: Monoid[Int] = ???

  lazy val booleanOr: Monoid[Boolean] = ???

  lazy val booleanAnd: Monoid[Boolean] = ???
