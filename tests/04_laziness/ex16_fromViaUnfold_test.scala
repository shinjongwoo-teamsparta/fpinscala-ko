package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex16Test extends PropSuite:
  test("Ex16.fromViaUnfold — take(n) 이 a until (a+n)")(genMidInt ** genMidInt):
    case n ** a =>
      assertEquals(LazyList.fromViaUnfold(a).take(n).toList, (a until (a + n)).toList)
