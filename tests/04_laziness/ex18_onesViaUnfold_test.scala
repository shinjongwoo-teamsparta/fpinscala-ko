package ko.ch04

import ko.common.*
import TestHelpers.*

class Ex18Test extends PropSuite:
  test("Ex18.onesViaUnfold — take(n) 이 List.fill(n)(1)")(genMidInt): n =>
    assertEquals(LazyList.onesViaUnfold.take(n).toList, SList.fill(n)(1))
