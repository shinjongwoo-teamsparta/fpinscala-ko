package ko.ch08

// ══════════════════════════════════════════════════════════════════
// Exercise 9.6 — 문맥 의존(context-sensitive) 파서
//
// 앞까지의 조합자(or, product, many, map2, ...)만으로는 "앞서 파싱한
// 값이 뒤 파싱 방법을 결정"하는 문맥 의존 문법을 다룰 수 없다. 이를
// 가능케 하는 조합자가 `flatMap` 이다:
//
//   p.flatMap(a => q(a))
//
// 즉 p 의 결과 a 를 보고 나서 "다음에 돌릴 파서" 를 고른다.
//
// 이 파일에서는 flatMap 위에 아래 두 파서를 만든다:
//
//   1) nonNegativeInt : Parser[Int]
//        연속된 숫자(0-9) 를 읽어 비음수 Int 로. 0 미만은 파싱되지
//        않아야 하고, 음수 부호('-') 로 시작하면 실패.
//
//   2) nConsecutiveAs : Parser[Int]
//        먼저 n(비음수 정수)을 읽고, 그 뒤로 'a' 문자를 **정확히 n 번**
//        인식해야 성공. 결과는 n 이 그대로.
//        예)  "0"       → 0
//             "1a"      → 1
//             "2aa"     → 2
//             "4aaaa"   → 4
//             "4baaa"   → 실패
//             "2aaaa"   → 2  (뒤에 남은 "aa" 는 검증 범위 밖)
//
// 힌트:
//   - 숫자는 `regex("[0-9]+".r)` 로 뽑고 `toIntOption` 으로 변환.
//     변환 실패 시 `fail("expected an integer")`.
//   - n 회 반복은 `char('a').listOfN(n)`.
//
// 시그니처
//   def nonNegativeInt[Parser[+_]](P: Parsers[Parser]): Parser[Int]
//   def nConsecutiveAs[Parser[+_]](P: Parsers[Parser]): Parser[Int]
// ══════════════════════════════════════════════════════════════════

object Ex05:

  def nonNegativeInt[Parser[+_]](P: Parsers[Parser]): Parser[Int] =
    import P.*
    ???

  def nConsecutiveAs[Parser[+_]](P: Parsers[Parser]): Parser[Int] =
    import P.*
    ???
