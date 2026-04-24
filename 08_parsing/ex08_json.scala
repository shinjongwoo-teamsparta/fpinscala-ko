package ko.ch08

// ══════════════════════════════════════════════════════════════════
// Exercise 9.9 — JSON 파서
//
// 지금까지 쌓아 올린 조합자를 사용해 JSON 값 하나를 파싱하는
// `Parser[JSON]` 을 만든다. JSON 문법은 다음과 같다 (간소화):
//
//   value     ::= lit | obj | array
//   lit       ::= "null" | number | string | "true" | "false"
//   array     ::= '[' (value (',' value)*)? ']'
//   obj       ::= '{' (pair (',' pair)*)?   '}'
//   pair      ::= string ':' value
//
// 최상위 입력은 obj 또는 array 로 시작해야 하며, 뒤에 붙는 공백을 무시
// 한 후 입력을 모두 소비했는지 확인한다.
//
// 쓸 만한 조합자(모두 Parsers trait 가 제공):
//   - string(s).token                     토큰
//   - double                              Double 리터럴
//   - escapedQuoted                       "..." 문자열 토큰
//   - p1 *> p2, p1 <* p2                  한쪽 버림 시퀀스
//   - p.sep(sep)                          구분자 분리 반복
//   - p.as(v)                             p 를 돌리고 결과는 v 로
//   - p1 | p2                             선택
//   - p.scope(msg)                        에러 라벨
//   - p.root                              eof 확인
//   - whitespace                          선행 공백 처리
//
// 시그니처
//   def jsonParser[Parser[+_]](P: Parsers[Parser]): Parser[JSON]
// ══════════════════════════════════════════════════════════════════

object Ex08:

  def jsonParser[Parser[+_]](P: Parsers[Parser]): Parser[JSON] =
    import P.*
    ???
