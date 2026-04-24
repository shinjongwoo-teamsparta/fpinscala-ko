package ko.ch08

import ko.common.{Gen, PropSuite}
import TestHelpers.*

class Ex03Test extends PropSuite:

  private val P = Reference
  import P.*

  test("Ex03.many — 'a' 반복 개수 셈")(Gen.unit(())): _ =>
    val numA = Ex03.many(P)(char('a')).map(_.size)
    assertEquals(numA.run("aaa"), Right(3))
    assertEquals(numA.run("a"), Right(1))
    assertEquals(numA.run("b"), Right(0))
    assertEquals(numA.run(""), Right(0))

  test("Ex03.many — 0회 매칭도 성공")(Gen.unit(())): _ =>
    val p = Ex03.many(P)(char('a'))
    assertEquals(p.run(""), Right(List.empty[Char]))
    assertEquals(p.run("zzz"), Right(List.empty[Char]))

  test("Ex03.many — 'a'|'b' 의 반복을 slice 로 본문 전체")(Gen.unit(())): _ =>
    val p = Ex03.many(P)(char('a') | char('b')).slice
    assertEquals(p.run("aaba"), Right("aaba"))
    assertEquals(p.run("abab"), Right("abab"))
    assertEquals(p.run(""), Right(""))

  test("Ex03.many — n 개의 'a' 를 정확히 n 으로")(genNonNegativeInt): n =>
    val limited = n.min(50)
    val s = "a" * limited
    val result = Ex03.many(P)(char('a')).map(_.size).run(s)
    assertEquals(result, Right(limited))
