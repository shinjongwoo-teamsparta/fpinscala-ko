package ko.ch08

// ══════════════════════════════════════════════════════════════════
// Exercise 9.8 — `map` 을 `flatMap`(+ `succeed`) 로
//
// flatMap 과 succeed 가 있으면 map 도 파생된다:
//
//   p.map(f) ≡ p.flatMap(a => succeed(f(a)))
//
// 시그니처
//   def map[Parser[+_], A, B](P: Parsers[Parser])(p: Parser[A])(f: A => B): Parser[B]
// ══════════════════════════════════════════════════════════════════

object Ex07:

  def map[Parser[+_], A, B](P: Parsers[Parser])(p: Parser[A])(f: A => B): Parser[B] =
    import P.*
    ???
