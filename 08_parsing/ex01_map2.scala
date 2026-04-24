package ko.ch08

// ══════════════════════════════════════════════════════════════════
// Exercise 9.1 — map2, many1
//
// `product` 와 `map` 을 **primitive 로 가정**하고, 그 위에서 `map2` 를
// 짠다. map2 는 두 파서의 결과를 함수로 합치는 콤비네이터:
//
//   (A, B) => C 에 대해  Parser[A], Parser[B]  ⟶  Parser[C]
//
// 이어서 `many1` 도 짠다. many1 은 p 를 적어도 **한 번 이상** 반복:
//
//   p.many1 : Parser[List[A]]   (최소 1 원소)
//
// 힌트:
//   - map2 는 `p.product(p2).map((a, b) => f(a, b))` 한 줄.
//   - many1 은 `p` 를 한 번 뽑고 뒤에 `p.many` 를 붙이면 된다.
//
// 시그니처 (Parsers 에 extension 으로 이미 있는 map2/many1 을 숨기고
// 학습자 판본으로 대체).
//   def map2[Parser[+_], A, B, C](P: Parsers[Parser])(
//     p: Parser[A], p2: => Parser[B])(f: (A, B) => C): Parser[C]
//   def many1[Parser[+_], A](P: Parsers[Parser])(p: Parser[A]): Parser[List[A]]
// ══════════════════════════════════════════════════════════════════

object Ex01:

  def map2[Parser[+_], A, B, C](P: Parsers[Parser])(
    p: Parser[A], p2: => Parser[B])(f: (A, B) => C): Parser[C] =
    import P.*
    ???

  def many1[Parser[+_], A](P: Parsers[Parser])(p: Parser[A]): Parser[List[A]] =
    import P.*
    ???
