package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex04Test extends PropSuite:
  test("Ex04.takeWhile — List.takeWhile 과 같은 결과")(genSmallInt ** genIntLazyList):
    case n ** lazyList =>
      assertEquals(lazyList.takeWhile(_ != n).toList, lazyList.toList.takeWhile(_ != n))
