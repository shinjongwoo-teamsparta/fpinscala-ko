package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex23Test extends PropSuite:
  test("Ex23.zipAll — scala.List.zipAll 과 같은 결과")(genIntLazyList ** genIntLazyList):
    case first ** second =>
      assertEquals(
        first.zipAll(second).toList,
        first.toList.map(Some(_)).zipAll(second.toList.map(Some(_)), None, None)
      )
