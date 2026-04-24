package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex24Test extends PropSuite:
  test("Ex24.sizeViaFold")(genIntTree): t =>
    assertEquals(t.sizeViaFold, treeToSList(t).length)

  test("Ex24.depthViaFold")(genIntTree): t =>
    t match
      case Tree.Leaf(_)      => assertEquals(t.depthViaFold, 0)
      case Tree.Branch(l, r) =>
        assertEquals(t.depthViaFold, 1 + l.depthViaFold.max(r.depthViaFold))

  test("Ex24.mapViaFold")(genIntTree): t =>
    assertEquals(
      treeToSList(t.mapViaFold(_.toString)),
      treeToSList(t).map(_.map(_.toString)),
    )
