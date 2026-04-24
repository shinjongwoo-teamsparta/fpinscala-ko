package ko.ch08

// ══════════════════════════════════════════════════════════════════
// Exercise 9.4 — `listOfN` 을 `map2`, `succeed` 로
//
// p 를 **정확히 n 번** 이어서 매칭하는 파서:
//
//   p.listOfN(n) : Parser[List[A]]
//
// n 이 0 이하이면 `succeed(Nil)`. 그렇지 않으면 `p ** listOfN(n - 1)` 를
// `::` 로 잇는다.
//
// 시그니처
//   def listOfN[Parser[+_], A](P: Parsers[Parser])(n: Int, p: Parser[A]): Parser[List[A]]
// ══════════════════════════════════════════════════════════════════

object Ex04:

  def listOfN[Parser[+_], A](P: Parsers[Parser])(n: Int, p: Parser[A]): Parser[List[A]] =
    import P.*
    ???
