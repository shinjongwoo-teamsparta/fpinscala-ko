package ko.ch08

// ══════════════════════════════════════════════════════════════════
// Exercise 9.3 — `many` 를 `or`, `map2`, `succeed` 만으로
//
// 책의 `many` 는 0 회 이상 반복이다:
//
//   p.many : Parser[List[A]]
//
// 이번엔 `many` 자체를 primitive 로 두지 않고, 이미 있는 조합자들로만
// 재귀적으로 짜 본다.
//
// 아이디어:
//   "p 가 성공하면 그 결과를 cons 하고 뒤에 다시 many 를 붙인다.
//    p 가 실패하면 빈 리스트로 성공시킨다."
//
//   many(p) = (p ** many(p)).map { case (h, t) => h :: t }  |  succeed(Nil)
//
// 주의: 엄격(strict) 언어라면 이 재귀는 무한 루프에 빠진다. 재귀 호출의
// 인자가 by-name 으로 들어가야 한다는 점에 유의. (Parsers 의 `or` 와
// `map2` 는 두 번째 인자를 `=> Parser[B]` 로 받고 있다.)
//
// 시그니처
//   def many[Parser[+_], A](P: Parsers[Parser])(p: Parser[A]): Parser[List[A]]
// ══════════════════════════════════════════════════════════════════

object Ex03:

  def many[Parser[+_], A](P: Parsers[Parser])(p: Parser[A]): Parser[List[A]] =
    import P.*
    ???
