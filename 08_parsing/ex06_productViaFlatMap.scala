package ko.ch08

// ══════════════════════════════════════════════════════════════════
// Exercise 9.7 — `product`, `map2` 를 `flatMap` 과 `map` 으로
//
// flatMap 이 있으면 product 와 map2 는 독립 primitive 일 필요가 없다.
//
//   p.product(p2)           ≡  p.flatMap(a => p2.map(b => (a, b)))
//   p.map2(p2)(f)           ≡  p.flatMap(a => p2.map(b => f(a, b)))
//
// 이 파일에서는 둘을 flatMap/map 만 써서 다시 구현한다.
//
// 시그니처
//   def product[Parser[+_], A, B](P: Parsers[Parser])(
//     p: Parser[A], p2: => Parser[B]): Parser[(A, B)]
//   def map2[Parser[+_], A, B, C](P: Parsers[Parser])(
//     p: Parser[A], p2: => Parser[B])(f: (A, B) => C): Parser[C]
// ══════════════════════════════════════════════════════════════════

object Ex06:

  def product[Parser[+_], A, B](P: Parsers[Parser])(
    p: Parser[A], p2: => Parser[B]): Parser[(A, B)] =
    import P.*
    ???

  def map2[Parser[+_], A, B, C](P: Parsers[Parser])(
    p: Parser[A], p2: => Parser[B])(f: (A, B) => C): Parser[C] =
    import P.*
    ???
