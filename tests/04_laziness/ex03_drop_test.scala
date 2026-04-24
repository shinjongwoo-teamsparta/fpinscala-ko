package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex03Test extends PropSuite:
  test("Ex03.drop — List.drop 과 같은 결과")(genSmallInt ** genIntLazyList):
    case n ** lazyList =>
      assertEquals(lazyList.drop(n).toList, lazyList.toList.drop(n))
