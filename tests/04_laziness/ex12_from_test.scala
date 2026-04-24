package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex12Test extends PropSuite:
  // 무한 LazyList. take(n) 으로만 확인.
  test("Ex12.from — take(n) 이 a until (a+n)")(genMidInt ** genMidInt):
    case n ** a =>
      assertEquals(LazyList.from(a).take(n).toList, (a until (a + n)).toList)
