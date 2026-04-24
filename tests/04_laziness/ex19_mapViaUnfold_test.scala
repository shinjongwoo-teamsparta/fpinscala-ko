package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex19Test extends PropSuite:
  test("Ex19.mapViaUnfold — List.map 과 같은 결과")(genSmallInt ** genIntLazyList):
    case n ** lazyList =>
      assertEquals(lazyList.mapViaUnfold(_ + n).toList, lazyList.toList.map(_ + n))
