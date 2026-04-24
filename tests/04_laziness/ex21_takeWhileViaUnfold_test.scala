package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex21Test extends PropSuite:
  test("Ex21.takeWhileViaUnfold — List.takeWhile 과 같은 결과")(genSmallInt ** genIntLazyList):
    case n ** lazyList =>
      assertEquals(lazyList.takeWhileViaUnfold(_ != n).toList, lazyList.toList.takeWhile(_ != n))
