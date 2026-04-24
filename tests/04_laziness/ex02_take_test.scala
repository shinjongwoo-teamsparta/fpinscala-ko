package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex02Test extends PropSuite:
  test("Ex02.take — List.take 와 같은 결과")(genSmallInt ** genIntLazyList):
    case n ** lazyList =>
      assertEquals(lazyList.take(n).toList, lazyList.toList.take(n))
