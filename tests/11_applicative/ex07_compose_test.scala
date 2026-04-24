package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex07Test extends PropSuite:

  private val O: Applicative[Option] = Applicative.optionMonad

  private given OO: Applicative[[x] =>> Option[Option[x]]] = Ex07.compose(O, O)

  test("Ex07.compose — unit")(genSmallInt): a =>
    assertEquals(OO.unit(a), Some(Some(a)))

  test("Ex07.compose — map2 정상 케이스")(genSmallInt ** genSmallInt):
    case a ** b =>
      val fa: Option[Option[Int]] = Some(Some(a))
      val fb: Option[Option[Int]] = Some(Some(b))
      assertEquals(fa.map2(fb)(_ + _), Some(Some(a + b)))

  test("Ex07.compose — 바깥 None")(genSmallInt): a =>
    val fa: Option[Option[Int]] = None
    val fb: Option[Option[Int]] = Some(Some(a))
    assertEquals(fa.map2(fb)(_ + _), None)

  test("Ex07.compose — 안쪽 None")(genSmallInt): a =>
    val fa: Option[Option[Int]] = Some(None)
    val fb: Option[Option[Int]] = Some(Some(a))
    assertEquals(fa.map2(fb)(_ + _), Some(None))
