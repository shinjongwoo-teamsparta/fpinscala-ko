package ko.ch09

import ko.common.{Gen, PropSuite}
import Monoid.stringMonoid

class Ex13Test extends PropSuite:
  given Monoid[String] = stringMonoid
  import Ex13.functionMonoid

  test("Ex13.functionMonoid[Int, String] — 법칙")(Gen.int): a =>
    val m: Monoid[Int => String] = functionMonoid[Int, String]
    val f: Int => String = i => if i % 2 == 0 then "even" else "odd"
    val g: Int => String = i => if i < 0 then "negative" else "positive"
    val h: Int => String = i => i.toString

    assertEquals(m.combine(f, m.empty)(a), f(a), "right identity")
    assertEquals(m.combine(m.empty, f)(a), f(a), "left identity")
    assertEquals(
      m.combine(f, m.combine(g, h))(a),
      m.combine(m.combine(f, g), h)(a),
      "associativity"
    )
