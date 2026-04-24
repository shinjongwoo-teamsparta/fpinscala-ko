package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex20Test extends PropSuite:
  test("Ex20.takeViaUnfold — List.take 와 같은 결과")(genSmallInt ** genIntLazyList):
    case n ** lazyList =>
      assertEquals(lazyList.takeViaUnfold(n).toList, lazyList.toList.take(n))
