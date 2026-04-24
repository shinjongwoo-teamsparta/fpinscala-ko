package ko.ch02

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex04Test extends PropSuite:
  import Ex04.dropWhile

  test("Ex04.dropWhile")(genIntList ** genSmallNum):
    case l ** n =>
      val f: Int => Boolean = _ <= n
      assertEquals(dropWhile(l, f), sListToList(listToSList(l).dropWhile(f)))
