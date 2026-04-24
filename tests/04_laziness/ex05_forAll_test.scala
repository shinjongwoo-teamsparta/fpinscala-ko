package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex05Test extends PropSuite:
  test("Ex05.forAll — n 이 리스트에 없을 때만 true")(genSmallInt ** genIntLazyList):
    case n ** lazyList =>
      assertEquals(lazyList.forAll(_ != n), !lazyList.toList.contains(n))
