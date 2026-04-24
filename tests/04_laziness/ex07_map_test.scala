package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex07Test extends PropSuite:
  test("Ex07.map — 각 원소에 f 적용")(genSmallInt ** genIntLazyList):
    case n ** lazyList =>
      assertEquals(lazyList.map(_ + n).toList, lazyList.toList.map(_ + n))
