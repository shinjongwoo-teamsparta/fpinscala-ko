package ko.ch09

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import ko.common.Common.genIntOption
import TestHelpers.assertMonoid

class Ex02Test extends PropSuite:
  import Ex02.optionMonoid
  import Monoid.dual

  test("Ex02.optionMonoid — 법칙")(genIntOption ** genIntOption ** genIntOption):
    case a ** b ** c => assertMonoid(optionMonoid[Int], a, b, c)

  test("Ex02.optionMonoid — empty 는 None")(Gen.unit(())): _ =>
    assertEquals(optionMonoid[Int].empty, None)

  test("Ex02.dual(optionMonoid) — 법칙")(
    genIntOption ** genIntOption ** genIntOption
  ):
    case a ** b ** c => assertMonoid(dual(optionMonoid[Int]), a, b, c)
