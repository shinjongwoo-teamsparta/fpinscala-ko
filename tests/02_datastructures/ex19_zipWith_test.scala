package ko.ch02

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex19Test extends PropSuite:
  import Ex19.zipWith

  test("Ex19.zipWith — 곱셈")(genIntList ** genIntList):
    case a ** b =>
      val expected =
        listToSList(a).zip(listToSList(b)).map((x, y) => x * y)
      assertEquals(zipWith[Int, Int, Int](a, b, _ * _), sListToList(expected))
