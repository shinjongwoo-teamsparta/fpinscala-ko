package ko.ch08

import scala.util.matching.Regex

// ══════════════════════════════════════════════════════════════════
// Reference — Parsers[Parser] 의 구체 구현 (책 9장 본문이 제공).
//
// Parser[+A] 는 "Location 을 받아 Result[A] 를 돌려주는 함수" 로 표현.
// Result 는 성공(Success) / 실패(Failure) 두 가지. 실패는
// committed 여부를 함께 담아, or 가 fallback 해야 하는지를 결정한다.
//
// 학습자는 이 Reference 구현 자체를 건드릴 필요 없이, ExNN 문제에서
// 요구하는 자신만의 조합자 판본을 짠 뒤 이 Reference 위에서 돌려
// 검증한다.
// ══════════════════════════════════════════════════════════════════

import Reference.Result.{Failure, Success}

object Reference extends Parsers[Reference.Parser]:

  type Parser[+A] = Location => Result[A]

  enum Result[+A]:
    case Success(get: A, length: Int)
    case Failure(get: ParseError, isCommitted: Boolean) extends Result[Nothing]

    def extract: Either[ParseError, A] = this match
      case Failure(e, _) => Left(e)
      case Success(a, _) => Right(a)

    /** attempt 에서 사용. committed 실패를 uncommitted 로 되돌린다. */
    def uncommit: Result[A] = this match
      case Failure(e, true) => Failure(e, false)
      case _                => this

    /** flatMap 에서 사용. */
    def addCommit(isCommitted: Boolean): Result[A] = this match
      case Failure(e, c) => Failure(e, c || isCommitted)
      case _             => this

    /** scope / label 에서 사용. */
    def mapError(f: ParseError => ParseError): Result[A] = this match
      case Failure(e, c) => Failure(f(e), c)
      case _             => this

    def advanceSuccess(n: Int): Result[A] = this match
      case Success(a, m) => Success(a, n + m)
      case _             => this

  def succeed[A](a: A): Parser[A] =
    _ => Success(a, 0)

  /** s1 이 offset 부터 s2 를 prefix 로 가지면 -1, 아니면 첫 다른 위치. */
  def firstNonmatchingIndex(s1: String, s2: String, offset: Int): Int =
    var i = 0
    while i + offset < s1.length && i < s2.length do
      if s1.charAt(i + offset) != s2.charAt(i) then return i
      i += 1
    if s1.length - offset >= s2.length then -1
    else s1.length - offset

  def string(w: String): Parser[String] =
    l =>
      val i = firstNonmatchingIndex(l.input, w, l.offset)
      if i == -1 then Success(w, w.length)
      else Failure(l.advanceBy(i).toError(s"'$w'"), i != 0)

  def regex(r: Regex): Parser[String] =
    l =>
      r.findPrefixOf(l.remaining) match
        case None    => Failure(l.toError(s"regex $r"), false)
        case Some(m) => Success(m, m.length)

  def fail(msg: String): Parser[Nothing] =
    l => Failure(l.toError(msg), true)

  extension [A](p: Parser[A])

    def run(s: String): Either[ParseError, A] =
      p(Location(s)).extract

    def or(p2: => Parser[A]): Parser[A] =
      l =>
        p(l) match
          case Failure(_, false) => p2(l)
          case r                 => r

    def attempt: Parser[A] = l => p(l).uncommit

    def flatMap[B](f: A => Parser[B]): Parser[B] =
      l =>
        p(l) match
          case Success(a, n) =>
            f(a)(l.advanceBy(n))
              .addCommit(n != 0)
              .advanceSuccess(n)
          case fail @ Failure(_, _) => fail

    def slice: Parser[String] =
      l =>
        p(l) match
          case Success(_, n)        => Success(l.slice(n), n)
          case fail @ Failure(_, _) => fail

    /** 스택을 쌓지 않도록 loop 로 구현한 `many`. */
    override def many: Parser[List[A]] =
      l =>
        val buf = new collection.mutable.ListBuffer[A]
        def go(p: Parser[A], offset: Int): Result[List[A]] =
          p(l.advanceBy(offset)) match
            case Success(a, n) =>
              buf += a
              go(p, offset + n)
            case Failure(e, true) => Failure(e, true)
            case Failure(_, _)    => Success(buf.toList, offset)
        go(p, 0)

    def scope(msg: String): Parser[A] =
      l => p(l).mapError(_.push(l, msg))

    def label(msg: String): Parser[A] =
      l => p(l).mapError(_.label(msg))
