package ko.ch02

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex18Test extends PropSuite:
  import Ex18.addPairwise

  test("Ex18.addPairwise")(genIntList ** genIntList):
    case a ** b =>
      val expected =
        listToSList(a).zip(listToSList(b)).map((x, y) => x + y)
      assertEquals(addPairwise(a, b), sListToList(expected))
