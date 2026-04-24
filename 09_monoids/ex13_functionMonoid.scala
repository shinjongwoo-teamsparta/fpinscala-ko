package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.17 — 반환값이 monoid 인 함수들의 monoid
//
// Monoid[B] 가 주어지면 임의의 A 에 대해 타입 A => B 인 함수들도
// monoid 를 이룬다. 두 함수를 combine 하는 자연스러운 방법은 "점별
// combine" : (f combine g)(a) = mb.combine(f(a), g(a)). 항등원은
// 모든 입력에 대해 mb.empty 를 돌려주는 상수 함수.
//
// ══════════════════════════════════════════════════════════════════

object Ex13:
  given functionMonoid[A, B](using mb: Monoid[B]): Monoid[A => B] with
    def combine(f: A => B, g: A => B): A => B = ???
    val empty: A => B = ???
