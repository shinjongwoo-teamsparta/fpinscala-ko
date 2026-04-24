package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex21Test extends PropSuite:
  test("Ex21.depth")(genIntTree): t =>
    t match
      case Tree.Leaf(_)      => assertEquals(t.depth, 0)
      case Tree.Branch(l, r) => assertEquals(t.depth, 1 + l.depth.max(r.depth))
