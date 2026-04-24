package ko.ch09

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import ko.common.Common.genString
import Monoid.stringMonoid
import TestHelpers.assertMonoid

class Ex12Test extends PropSuite:
  import Ex01.intAddition

  given Monoid[Int] = intAddition
  given Monoid[String] = stringMonoid
  import Ex12.productMonoid

  test("Ex12.productMonoid[String, Int] — 법칙")(
    genString ** genString ** genString ** Gen.int ** Gen.int ** Gen.int
  ):
    case a1 ** b1 ** c1 ** a2 ** b2 ** c2 =>
      assertMonoid(productMonoid[String, Int], (a1, a2), (b1, b2), (c1, c2))

  test("Ex12.productMonoid — empty 는 성분별 empty")(Gen.unit(())): _ =>
    assertEquals(productMonoid[String, Int].empty, ("", 0))

  test("Ex12.productMonoid — combine 은 성분별 combine")(Gen.unit(())): _ =>
    val m = productMonoid[String, Int]
    assertEquals(m.combine(("a", 1), ("b", 2)), ("ab", 3))
