package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex11Test extends PropSuite:
  // 무한 LazyList. take(n) 으로만 잘라서 비교 — 절대 toList 전체를 부르지 말 것.
  test("Ex11.continually — take(n) 이 List.fill(n)(a)")(genMidInt ** genMidInt):
    case n ** a =>
      assertEquals(LazyList.continually(a).take(n).toList, SList.fill(n)(a))
