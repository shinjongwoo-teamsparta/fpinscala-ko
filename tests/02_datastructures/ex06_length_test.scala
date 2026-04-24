package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex06Test extends PropSuite:
  import Ex06.length

  test("Ex06.length")(genIntList): l =>
    assertEquals(length(l), listToSList(l).length)
