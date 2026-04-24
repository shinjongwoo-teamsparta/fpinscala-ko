package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex25Test extends PropSuite:
  test("Ex25.firstPositive — 잎 순회에서 첫 양수, 없으면 마지막 잎")(genIntTree): t =>
    val flat = treeToSList(t)
    val expected = flat.flatten.find(_ > 0).getOrElse(flat.last.get)
    assertEquals(t.firstPositive, expected)
