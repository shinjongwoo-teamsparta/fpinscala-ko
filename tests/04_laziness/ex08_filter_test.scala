package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex08Test extends PropSuite:
  test("Ex08.filter — p 를 만족하는 원소만")(genSmallInt ** genIntLazyList):
    case n ** lazyList =>
      assertEquals(lazyList.filter(_ != n).toList, lazyList.toList.filter(_ != n))
