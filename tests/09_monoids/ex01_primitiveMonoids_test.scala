package ko.ch09

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.assertMonoid

class Ex01Test extends PropSuite:
  import Ex01.*

  test("Ex01.intAddition")(Gen.int ** Gen.int ** Gen.int):
    case a ** b ** c => assertMonoid(intAddition, a, b, c)

  test("Ex01.intAddition — 구체값")(Gen.unit(())): _ =>
    assertEquals(intAddition.empty, 0)
    assertEquals(intAddition.combine(3, 4), 7)

  test("Ex01.intMultiplication")(Gen.int ** Gen.int ** Gen.int):
    case a ** b ** c => assertMonoid(intMultiplication, a, b, c)

  test("Ex01.intMultiplication — 구체값")(Gen.unit(())): _ =>
    assertEquals(intMultiplication.empty, 1)
    assertEquals(intMultiplication.combine(3, 4), 12)

  test("Ex01.booleanOr")(Gen.boolean ** Gen.boolean ** Gen.boolean):
    case a ** b ** c => assertMonoid(booleanOr, a, b, c)

  test("Ex01.booleanOr — 구체값")(Gen.unit(())): _ =>
    assertEquals(booleanOr.empty, false)
    assertEquals(booleanOr.combine(true, false), true)
    assertEquals(booleanOr.combine(false, false), false)

  test("Ex01.booleanAnd")(Gen.boolean ** Gen.boolean ** Gen.boolean):
    case a ** b ** c => assertMonoid(booleanAnd, a, b, c)

  test("Ex01.booleanAnd — 구체값")(Gen.unit(())): _ =>
    assertEquals(booleanAnd.empty, true)
    assertEquals(booleanAnd.combine(true, false), false)
    assertEquals(booleanAnd.combine(true, true), true)
