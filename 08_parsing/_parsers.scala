package ko.ch08

import java.util.regex.Pattern
import scala.util.matching.Regex

// ══════════════════════════════════════════════════════════════════
// 08장 공용 ADT/추상 — Parser combinator 프레임워크
//
// 책 9장은 "파서 콤비네이터 라이브러리를 직접 설계한다" 는 장이다.
// 그래서 이 챕터의 구조는 다른 장과 조금 다르다:
//
//   1. Parsers[Parser[+_]]  — "어떤 표현형을 쓰든 상관없이, Parser 위에
//      어떤 primitive/조합자가 있어야 하는가" 를 기술한 **대수(algebra)**.
//      (이 파일.)
//
//   2. Reference            — 위 대수를 만족시키는 한 가지 구체 구현.
//      Location => Result[A] 형태. (_reference.scala.)
//
//   3. JSON                 — 위 콤비네이터 위에서 JSON 파서를 짠다.
//      (_json.scala 에 ADT 정의, ex_json.scala 가 본 문제.)
//
// 학습자가 `ko.ch08.Parsers` trait 를 새로 만드는 게 아니라, **이미 주어진
// Parsers 위에서 각 exercise 가 요구하는 combinator 를 자기 이름(ExNN.xxx)
// 으로 따로 짜서** 테스트로 돌려보는 방식이다. 책이 제공한 combinator 들은
// 아래에 기본 구현으로 유지해 JSON exercise(9.9) 같은 뒷부분에서 그대로
// 쓸 수 있게 해 두었다.
//
// 개별 exercise 파일(exNN_*.scala) 상단에 어떤 메서드를 재작성하는 것인지
// 명시한다. 예를 들어 ex01_map2.scala 는 `Parsers` 의 기본 `map2` 를 흉내
// 내는 `Ex01.map2` 를 정의하고, 테스트는 Reference 위에서 Ex01.map2 의
// 동작을 확인한다.
// ══════════════════════════════════════════════════════════════════

trait Parsers[Parser[+_]]:

  // ── 1) 원시(primitive) 조합자 ────────────────────────────────────
  // 구체 구현마다 직접 제공해야 하는 부분. 이들이 모든 것의 바탕.

  /** 주어진 문자열 리터럴을 그대로 인식한다. */
  def string(s: String): Parser[String]

  /** 항상 성공하고 입력을 소비하지 않으며, 주어진 값을 돌려준다. */
  def succeed[A](a: A): Parser[A]

  /** 항상 주어진 메시지로 실패한다. */
  def fail(msg: String): Parser[Nothing]

  /** 주어진 정규표현식 prefix 매칭. */
  def regex(r: Regex): Parser[String]

  // ── 2) 위 primitive 위에 쌓이는 조합자들 ────────────────────────
  // 책 9장의 exercise 들은 결국 이 조합자들 중 어느 하나를 "내 판본으로
  // 구현해 보라" 는 형태. 아래는 JSON exercise(9.9) 등 후속 문제에서
  // 그대로 쓰기 위해 답안 쪽 구현을 유지해 둔 것이다.
  //
  // 학습자는 Parsers 의 이 구현들을 건드리지 말고, ExNN.xxx 로 자기
  // 판본을 따로 정의한다.

  def char(c: Char): Parser[Char] =
    string(c.toString).map(_.charAt(0))

  def defaultSucceed[A](a: A): Parser[A] =
    string("").map(_ => a)

  /** 공백(0개 이상)을 먹는다. */
  def whitespace: Parser[String] = regex("\\s*".r)

  /** 숫자 1개 이상. */
  def digits: Parser[String] = regex("\\d+".r)

  /** 주어진 문자열이 나타날 때까지 비탐욕적으로 소비. */
  def thru(s: String): Parser[String] = regex((".*?" + Pattern.quote(s)).r)

  /** 간단한 따옴표 문자열 리터럴("foo"). 이스케이프는 다루지 않는다. */
  def quoted: Parser[String] = string("\"") *> thru("\"").map(_.dropRight(1))

  /** `quoted` 를 label 붙이고 토큰화. 이스케이프는 연습문제용으로 남겨 둠. */
  def escapedQuoted: Parser[String] =
    quoted.label("string literal").token

  /** C/Java 스타일 floating point 리터럴을 문자열로. */
  def doubleString: Parser[String] =
    regex("[-+]?([0-9]*\\.)?[0-9]+([eE][-+]?[0-9]+)?".r).token

  /** 위를 Double 로. */
  def double: Parser[Double] =
    doubleString.map(_.toDouble).label("double literal")

  /** 빈 입력에서만 성공. root 에서 사용. */
  def eof: Parser[String] =
    regex("\\z".r).label("unexpected trailing characters")

  extension [A](p: Parser[A])

    /** 입력 문자열에 대해 파서를 돌린다. */
    def run(input: String): Either[ParseError, A]

    /** 첫 파서가 uncommitted 로 실패하면 두 번째를 시도. */
    infix def or(p2: => Parser[A]): Parser[A]
    def |(p2: => Parser[A]): Parser[A] = p.or(p2)

    /** 파서를 "uncommitted" 로 되돌리는 장치 (책 9.6 절 이후). */
    def attempt: Parser[A]

    def listOfN(n: Int): Parser[List[A]] =
      if n <= 0 then succeed(Nil)
      else p.map2(p.listOfN(n - 1))(_ :: _)

    def map[B](f: A => B): Parser[B] =
      p.flatMap(f andThen succeed)

    def map2[B, C](p2: => Parser[B])(f: (A, B) => C): Parser[C] =
      p.product(p2).map((a, b) => f(a, b))

    def many: Parser[List[A]] =
      p.map2(p.many)(_ :: _) | succeed(Nil)

    def many1: Parser[List[A]] =
      p.map2(p.many)(_ :: _)

    /** 성공 시 해당 구간을 문자열로 잘라 돌린다. */
    def slice: Parser[String]

    def opt: Parser[Option[A]] =
      p.map(Some(_)) | succeed(None)

    def product[B](p2: => Parser[B]): Parser[(A, B)] =
      p.flatMap(a => p2.map(b => (a, b)))

    def **[B](p2: => Parser[B]): Parser[(A, B)] = product(p2)

    def flatMap[B](f: A => Parser[B]): Parser[B]

    def label(msg: String): Parser[A]

    def scope(msg: String): Parser[A]

    /** 왼쪽 파서 결과를 버리고 오른쪽만 취한다. */
    def *>[B](p2: => Parser[B]): Parser[B] =
      p.slice.map2(p2)((_, b) => b)

    /** 오른쪽 파서 결과를 버리고 왼쪽만 취한다. */
    def <*(p2: => Parser[Any]): Parser[A] =
      p.map2(p2.slice)((a, _) => a)

    /** attempt 후 뒤따르는 공백을 먹는다. 토큰 파싱 표준 패턴. */
    def token: Parser[A] = p.attempt <* whitespace

    /** 0개 이상, 구분자 `separator` 로 나뉜 `p` 들. */
    def sep(separator: Parser[Any]): Parser[List[A]] =
      p.sep1(separator) | succeed(Nil)

    /** 1개 이상, 구분자로 나뉜 `p` 들. */
    def sep1(separator: Parser[Any]): Parser[List[A]] =
      p.map2((separator *> p).many)(_ :: _)

    def as[B](b: B): Parser[B] = p.slice.map(_ => b)

    /** 동일 우선순위의 좌결합 연산자. */
    def opL(op: Parser[(A, A) => A]): Parser[A] =
      p.map2((op ** p).many)((h, t) => t.foldLeft(h)((a, b) => b._1(a, b._2)))

    /** `p` 다음에 입력이 모두 소비되었는지 확인. */
    def root: Parser[A] =
      p <* eof

end Parsers

// ── Location / ParseError ──────────────────────────────────────────
// 에러 위치와 에러 스택. Reference 구현과 JSON 파서 양쪽에서 공통으로 쓴다.

case class Location(input: String, offset: Int = 0):

  lazy val line: Int = input.slice(0, offset + 1).count(_ == '\n') + 1

  lazy val col: Int = input.slice(0, offset + 1).lastIndexOf('\n') match
    case -1        => offset + 1
    case lineStart => offset - lineStart

  def toError(msg: String): ParseError =
    ParseError(List((this, msg)))

  def advanceBy(n: Int): Location = copy(offset = offset + n)

  def remaining: String = input.substring(offset)

  def slice(n: Int): String = input.substring(offset, offset + n)

  def currentLine: String =
    if input.length > 1 then
      val itr = input.linesIterator.drop(line - 1)
      if itr.hasNext then itr.next() else ""
    else ""

  def columnCaret: String = (" " * (col - 1)) + "^"

case class ParseError(stack: List[(Location, String)] = Nil):
  def push(loc: Location, msg: String): ParseError =
    copy(stack = (loc, msg) :: stack)

  def label(s: String): ParseError =
    ParseError(latestLoc.map((_, s)).toList)

  def latest: Option[(Location, String)] = stack.lastOption
  def latestLoc: Option[Location] = latest.map(_._1)

  override def toString: String =
    if stack.isEmpty then "no error message"
    else
      val collapsed = collapseStack(stack)
      val context =
        collapsed.lastOption.map("\n\n" + _._1.currentLine).getOrElse("") +
          collapsed.lastOption.map("\n" + _._1.columnCaret).getOrElse("")
      collapsed.map((loc, msg) => s"${formatLoc(loc)} $msg").mkString("\n") + context

  private def collapseStack(s: List[(Location, String)]): List[(Location, String)] =
    s.groupBy(_._1).view
      .mapValues(_.map(_._2).mkString("; "))
      .toList
      .sortBy(_._1.offset)

  private def formatLoc(l: Location): String = s"${l.line}.${l.col}"
