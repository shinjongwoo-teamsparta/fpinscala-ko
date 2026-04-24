package ko.ch02

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex10Test extends PropSuite:
  import Ex10.appendViaFoldRight

  test("Ex10.appendViaFoldRight")(genIntList ** genIntList):
    case a ** b =>
      assertEquals(
        appendViaFoldRight(a, b),
        sListToList(listToSList(a) ++ listToSList(b)),
      )
