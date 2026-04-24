package ko.ch08

import ko.common.{Gen, PropSuite}
import TestHelpers.*

class Ex04Test extends PropSuite:

  private val P = Reference
  import P.*

  test("Ex04.listOfN — 정확히 3번 반복")(Gen.unit(())): _ =>
    val p = Ex04.listOfN(P)(3, string("ab") | string("cad"))
    assertEquals(p.run("ababcad"), Right(List("ab", "ab", "cad")))
    assertEquals(p.run("cadabab"), Right(List("cad", "ab", "ab")))
    assertEquals(p.run("ababab"), Right(List("ab", "ab", "ab")))
    assertEquals(p.run("cadcadcad"), Right(List("cad", "cad", "cad")))
    assertEquals(p.run("ababcad_any_another_string"), Right(List("ab", "ab", "cad")))
    assert(p.run("abab").isLeft)

  test("Ex04.listOfN — n=0 은 빈 리스트로 성공")(Gen.unit(())): _ =>
    val p = Ex04.listOfN(P)(0, char('a'))
    assertEquals(p.run(""), Right(Nil))
    assertEquals(p.run("anything"), Right(Nil))

  test("Ex04.listOfN — n 개의 'a' 를 읽는다")(genNonNegativeInt): n =>
    val limited = n.min(30)
    val p = Ex04.listOfN(P)(limited, char('a'))
    val s = "a" * limited
    assertEquals(p.run(s), Right(List.fill(limited)('a')))

  test("Ex04.listOfN — 부족하면 실패")(Gen.unit(())): _ =>
    val p = Ex04.listOfN(P)(3, char('a'))
    assert(p.run("aa").isLeft)
    assert(p.run("").isLeft)
