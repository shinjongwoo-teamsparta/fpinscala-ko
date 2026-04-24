package ko.ch02

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

import scala.util.Try

class Ex20Test extends PropSuite:
  import Ex20.hasSubsequence

  test("Ex20.hasSubsequence — 자명 케이스들")(genIntList ** genSmallNum):
    case l ** n =>
      assert(hasSubsequence(l, List.Nil))
      assert(hasSubsequence(l, l))
      assert(hasSubsequence(l, Try(Ex05.init(l)).getOrElse(List.Nil)))
      assert(hasSubsequence(l, Try(Ex01.tail(l)).getOrElse(List.Nil)))
      assert(hasSubsequence(l, Ex03.drop(l, n)))

  test("Ex20.hasSubsequence — 무작위 두 리스트")(genIntList ** genIntList):
    case l1 ** l2 =>
      assertEquals(
        hasSubsequence(l1, l2),
        listToSList(l1).containsSlice(listToSList(l2)),
      )
