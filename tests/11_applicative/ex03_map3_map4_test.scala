package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex03Test extends PropSuite:

  private given F: Applicative[Option] = Applicative.optionMonad

  test("Ex03.map3 — 세 Some 이면 함수 적용")(
    genSmallInt ** genSmallInt ** genSmallInt
  ):
    case a ** b ** c =>
      assertEquals(
        Ex03.map3(F)(Some(a), Some(b), Some(c))((x: Int, y: Int, z: Int) => x + y + z),
        Some(a + b + c)
      )

  test("Ex03.map3 — 하나라도 None 이면 None")(genSmallInt ** genSmallInt):
    case a ** b =>
      assertEquals(
        Ex03.map3(F)(Some(a), None: Option[Int], Some(b))((x: Int, y: Int, z: Int) => x + y + z),
        None
      )

  test("Ex03.map4 — 네 Some 이면 함수 적용")(
    genSmallInt ** genSmallInt ** genSmallInt ** genSmallInt
  ):
    case a ** b ** c ** d =>
      val aa: Int = a
      val bb: Int = b
      val cc: Int = c
      val dd: Int = d
      assertEquals(
        Ex03.map4(F)(Some(aa), Some(bb), Some(cc), Some(dd)):
          (x: Int, y: Int, z: Int, w: Int) => x + y + z + w,
        Some(aa + bb + cc + dd)
      )

  test("Ex03.map4 — 하나라도 None 이면 None")(genSmallInt): a =>
    assertEquals(
      Ex03.map4(F)(Some(a), Some(a), Some(a), None: Option[Int]):
        (x: Int, y: Int, z: Int, w: Int) => x + y + z + w,
      None
    )
