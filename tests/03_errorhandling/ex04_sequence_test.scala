package ko.ch03

import ko.common.*
import TestHelpers.*

class Ex04Test extends PropSuite:

  test("Ex04.sequence")(genOptionSeq): optionList =>
    val expected: Option[List[Int]] =
      if optionList.contains(Option.None) then Option.None
      else
        val xs = optionList.flatMap:
          case Option.None    => Nil
          case Option.Some(a) => List(a)
        Option.Some(xs)
    assertEquals(Ex04.sequence(optionList), expected)
