package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex06Test extends PropSuite:

  private val O: Applicative[Option] = Applicative.optionMonad

  // (Option, Option) 의 product 는 자리별 map2. 학습자 구현의 unit/map2
  // 가 올바른지 확인.
  private given OO: Applicative[[x] =>> (Option[x], Option[x])] = Ex06.product(O, O)

  test("Ex06.product — unit 은 쌍의 unit")(genSmallInt): a =>
    assertEquals(OO.unit(a), (Some(a), Some(a)))

  test("Ex06.product — map2 는 자리별 map2")(
    genSmallInt ** genSmallInt ** genSmallInt ** genSmallInt
  ):
    case a ** b ** c ** d =>
      val aa: Int = a
      val bb: Int = b
      val cc: Int = c
      val dd: Int = d
      val p1: (Option[Int], Option[Int]) = (Some(aa), Some(bb))
      val p2: (Option[Int], Option[Int]) = (Some(cc), Some(dd))
      val r = p1.map2(p2)((x: Int, y: Int) => x + y)
      assertEquals(r, (Some(aa + cc), Some(bb + dd)))

  test("Ex06.product — 한쪽 None 이면 그 자리만 None")(genSmallInt): a =>
    val p1: (Option[Int], Option[Int]) = (Some(a), None)
    val p2: (Option[Int], Option[Int]) = (Some(a), Some(a))
    val r = p1.map2(p2)((x: Int, y: Int) => x + y)
    assertEquals(r, (Some(a + a), None))
