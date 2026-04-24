package ko.ch12

import scala.util.Try
import scala.io.StdIn.readLine

// ══════════════════════════════════════════════════════════════════
// 12장 공용 ADT: Console effect
//
// 책 13.4 장에서 Free 를 "특정 effect 종류" 에 가둘 수 있음을 보여 주는
// 대표 예. Console 은 두 가지 원시 effect 만 갖는다:
//   ReadLine            : Option[String]  (EOF 에서 None)
//   PrintLine(msg)      : Unit
//
// Free[Console, A] 는 "Console 만 쓰는 프로그램" 이다. side-effect 를
// 실제로 수행하는 해석기(toThunk) 와, 순수 값으로 바꿔 주는 해석기
// (toReader / toState) 가 함께 제공된다. 여기서는 학습자가 ex04 에서
// `unsafeRunConsole` 를 구성하는 데 필요한 `toThunk` 만 둔다.
// ══════════════════════════════════════════════════════════════════

enum Console[A]:
  case ReadLine extends Console[Option[String]]
  case PrintLine(line: String) extends Console[Unit]

  /** Console 한 단계를 "지연된 thunk" 로. 해석 시점에야 IO 를 친다. */
  def toThunk: () => A = this match
    case ReadLine        => () => Try(readLine()).toOption
    case PrintLine(line) => () => println(line)

object Console:
  /** `Free[Console, Option[String]]` 레벨의 ReadLine 액션. */
  def readLn: Free[Console, Option[String]] =
    Free.Suspend(ReadLine)

  /** `Free[Console, Unit]` 레벨의 PrintLine 액션. */
  def printLn(line: String): Free[Console, Unit] =
    Free.Suspend(PrintLine(line))
