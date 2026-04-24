package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex17Test extends PropSuite:
  test("Ex17.continuallyViaUnfold — take(n) 이 List.fill(n)(a)")(genMidInt ** genMidInt):
    case n ** a =>
      assertEquals(LazyList.continuallyViaUnfold(a).take(n).toList, SList.fill(n)(a))
