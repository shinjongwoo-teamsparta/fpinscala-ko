package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex01Test extends PropSuite:

  // optionMonad 는 flatMap override 로 map2 가 돈다. 이걸 given 으로 제공
  // 하면 학습자 Ex01.apply / Ex01.map2 를 검증할 수 있다.
  private given F: Applicative[Option] = Applicative.optionMonad

  test("Ex01.apply — Option 위에서 동작")(genIntOption ** genIntOption):
    case oa ** ob =>
      val fab: Option[Int => Int] = oa.map(x => (y: Int) => x + y)
      val expected = (oa, ob) match
        case (Some(a), Some(b)) => Some(a + b)
        case _                  => None
      assertEquals(Ex01.apply(F)(fab)(ob), expected)

  test("Ex01.apply — 함수가 None 이면 결과도 None")(genIntOption): ob =>
    val fab: Option[Int => Int] = None
    assertEquals(Ex01.apply(F)(fab)(ob), None)

  test("Ex01.map2 — Option 위에서 동작")(genIntOption ** genIntOption):
    case oa ** ob =>
      val expected = (oa, ob) match
        case (Some(a), Some(b)) => Some(a + b)
        case _                  => None
      assertEquals(Ex01.map2(F)(oa, ob)(_ + _), expected)

  test("Ex01.map2 — Some/Some 케이스")(genSmallInt ** genSmallInt):
    case a ** b =>
      assertEquals(Ex01.map2(F)(Some(a), Some(b))(_ * _), Some(a * b))

  test("Ex01.map2 — 한쪽이 None 이면 None")(genIntOption): oa =>
    assertEquals(Ex01.map2(F)(oa, None: Option[Int])(_ + _), None)
    assertEquals(Ex01.map2(F)(None: Option[Int], oa)(_ + _), None)
