package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex05Test extends PropSuite:

  test("Ex05.replicateM — Option(n) 를 k 번")(genInt ** genSmallN):
    case n ** k =>
      val out = Ex01.optionMonad.replicateM(k, Some(n))
      assertEquals(out, Some(List.fill(k)(n)))

  test("Ex05.replicateM — None 은 그대로 None")(genSmallN): k =>
    val out: Option[List[Int]] =
      if k == 0 then Ex01.optionMonad.replicateM(k, None: Option[Int])
      else Ex01.optionMonad.replicateM(k, None: Option[Int])
    val expected = if k == 0 then Some(Nil) else None
    assertEquals(out, expected)

  test("Ex05.replicateM — List 는 길이 n 의 조합 2^k 개")(genSmallN): k =>
    val out = Ex03.listMonad.replicateM(k, List(0, 1))
    assertEquals(out.length, math.pow(2, k).toInt)
    assert(out.forall(_.length == k))

  test("Ex05.replicateM — Id")(genInt ** genSmallN):
    case n ** k =>
      assertEquals(Id.idMonad.replicateM(k, Id(n)), Id(List.fill(k)(n)))
