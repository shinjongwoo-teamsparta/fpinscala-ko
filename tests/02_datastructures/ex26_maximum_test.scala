package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex26Test extends PropSuite:
  test("Ex26.maximum")(genIntTree): t =>
    assertEquals(t.maximum, treeToSList(t).max.getOrElse(0))
