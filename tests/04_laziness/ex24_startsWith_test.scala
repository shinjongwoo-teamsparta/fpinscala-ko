package ko.ch04

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex24Test extends PropSuite:
  test("Ex24.startsWith — scala.List.startsWith 과 같은 결과")(genIntLazyList ** genIntLazyList):
    case list1 ** list2 =>
      assertEquals(list1.startsWith(list2), list1.toList.startsWith(list2.toList))
      assert(list1.startsWith(LazyList.empty))
      assert(list1.startsWith(list1))
