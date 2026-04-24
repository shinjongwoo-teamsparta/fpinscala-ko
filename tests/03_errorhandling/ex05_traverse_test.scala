package ko.ch03

import ko.common.*
import TestHelpers.*

class Ex05Test extends PropSuite:

  private val strToOptInt: String => Option[Int] =
    s => s.toIntOption match
      case SNone        => Option.None
      case SSome(value) => Option.Some(value)

  test("Ex05.traverse")(genStringList): list =>
    val expected: Option[List[Int]] =
      if list.contains("one") then Option.None
      else Option.Some(list.flatMap(_.toIntOption))
    assertEquals(Ex05.traverse(list)(strToOptInt), expected)
