package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex27Test extends PropSuite:
  test("Ex27.maximumViaFold")(genIntTree): t =>
    assertEquals(t.maximumViaFold, treeToSList(t).max.getOrElse(0))
