package ko.ch02

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex03Test extends PropSuite:
  import Ex03.drop

  test("Ex03.drop")(genIntList ** genSmallNum):
    case l ** n =>
      assertEquals(drop(l, n), sListToList(listToSList(l).drop(n)))
