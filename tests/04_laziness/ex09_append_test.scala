package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex09Test extends PropSuite:
  test("Ex09.append — 두 LazyList 이어 붙이기")(genIntLazyList ** genIntLazyList):
    case first ** second =>
      assertEquals(first.append(second).toList, first.toList ++ second.toList)
