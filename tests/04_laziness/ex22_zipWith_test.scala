package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex22Test extends PropSuite:
  test("Ex22.zipWith — 덧셈으로 두 리스트 쌍 결합")(genIntLazyList ** genIntLazyList):
    case first ** second =>
      assertEquals(
        first.zipWith(second)(_ + _).toList,
        first.toList.zip(second.toList).map(_ + _)
      )
