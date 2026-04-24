package ko.ch09

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`

class Ex03Test extends PropSuite:
  import Ex03.endoMonoid

  test("Ex03.endoMonoid")(Gen.int ** Gen.int ** Gen.int ** Gen.int):
    case i0 ** i1 ** i2 ** i3 =>
      val m = endoMonoid[Int]
      val a: Int => Int = _ + i1
      val b: Int => Int = _ - i2
      val c: Int => Int = _ * i3

      assertEquals(m.combine(a, m.empty)(i0), a(i0), "right identity")
      assertEquals(m.combine(m.empty, a)(i0), a(i0), "left identity")
      assertEquals(
        m.combine(a, m.combine(b, c))(i0),
        m.combine(m.combine(a, b), c)(i0),
        "associativity"
      )
