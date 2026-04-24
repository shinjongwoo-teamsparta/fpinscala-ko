package ko.ch03

import ko.common.*
import TestHelpers.*

class Ex01Test extends PropSuite:

  private val intToString: Int => String = _.toString
  private val intToOptString: Int => Option[String] = a => Option.Some(a.toString)
  private val otherOpt: Option[Int] = Option.Some(1)

  test("Ex01.map")(genIntOption):
    case Option.None    => assertEquals(Option.None.map(intToString), Option.None)
    case Option.Some(n) => assertEquals(Option.Some(n).map(intToString), Option.Some(n.toString))

  test("Ex01.getOrElse")(genIntOption):
    case Option.None    => assertEquals(Option.None.getOrElse(1), 1)
    case Option.Some(n) => assertEquals(Option.Some(n).getOrElse(1), n)

  test("Ex01.flatMap")(genIntOption):
    case Option.None    => assertEquals(Option.None.flatMap(intToOptString), Option.None)
    case Option.Some(n) => assertEquals(Option.Some(n).flatMap(intToOptString), Option.Some(n.toString))

  test("Ex01.orElse")(genIntOption):
    case Option.None => assertEquals(Option.None.orElse(otherOpt), otherOpt)
    case opt         => assertEquals(opt.orElse(otherOpt), opt)

  test("Ex01.filter")(genIntOption):
    case Option.None => assertEquals(Option.None.filter(a => a == 42), Option.None)
    case Option.Some(n) =>
      assertEquals(Option.Some(n).filter(a => a == n), Option.Some(n))
      assertEquals(Option.Some(n).filter(a => a == n + 1), Option.None)
