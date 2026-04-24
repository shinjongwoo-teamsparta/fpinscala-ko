package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*
import Applicative.Validated
import Applicative.Validated.{Valid, Invalid}

class Ex05Test extends PropSuite:

  private given listMonoid: Monoid[List[String]] = Monoid.listMonoid[String]

  private given A: Applicative[[x] =>> Validated[List[String], x]] =
    Ex05.validatedApplicative[List[String]]

  // Validated 는 우리 ADT 라 extension 과 충돌 없음. given A 가 scope 에
  // 있으면 `.map2` 가 A 의 map2 로 해결된다.
  type V[x] = Validated[List[String], x]

  test("Ex05.unit — Valid(a)")(genSmallInt): a =>
    assertEquals(A.unit(a), Valid(a))

  test("Ex05.map2 — 둘 다 Valid 면 함수 적용")(genSmallInt ** genSmallInt):
    case a ** b =>
      val va: V[Int] = Valid(a)
      val vb: V[Int] = Valid(b)
      val r = va.map2(vb)(_ + _)
      assertEquals(r, Valid(a + b))

  test("Ex05.map2 — 한쪽이 Invalid 면 그 오류를 낸다")(genSmallInt): a =>
    val va: V[Int] = Valid(a)
    val vb: V[Int] = Invalid(List("e1"))
    assertEquals(va.map2(vb)(_ + _), Invalid(List("e1")))
    assertEquals(vb.map2(va)(_ + _), Invalid(List("e1")))

  test("Ex05.map2 — 둘 다 Invalid 면 오류 누적")(Gen.unit(())): _ =>
    val v1: V[Int] = Invalid(List("e1"))
    val v2: V[Int] = Invalid(List("e2"))
    assertEquals(v1.map2(v2)(_ + _), Invalid(List("e1", "e2")))

  test("Ex05.map2 — 세 필드 모두 오류면 셋 다 모인다")(Gen.unit(())): _ =>
    val v1: V[Int] = Invalid(List("a"))
    val v2: V[Int] = Invalid(List("b"))
    val v3: V[Int] = Invalid(List("c"))
    val r = v1.map2(v2)((_, _)).map2(v3)((_, _))
    assertEquals(r, Invalid(List("a", "b", "c")))
