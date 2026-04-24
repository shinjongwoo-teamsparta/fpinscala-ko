package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex10Test extends PropSuite:
  test("Ex10.flatMap — List.flatMap 과 같은 결과")(genSmallInt ** genIntLazyList):
    case n ** lazyList =>
      assertEquals(
        lazyList.flatMap(a => LazyList(a + n)).toList,
        lazyList.toList.flatMap(a => SList(a + n))
      )
