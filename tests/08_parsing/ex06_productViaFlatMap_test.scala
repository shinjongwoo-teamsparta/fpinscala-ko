package ko.ch08

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex06Test extends PropSuite:

  private val P = Reference

  test("Ex06.product — (A, B) 쌍")(Gen.unit(())): _ =>
    val p = Ex06.product(P)(P.char('a'), P.char('b'))
    assertEquals(p.run("ab"), Right(('a', 'b')))
    assert(p.run("a").isLeft)
    assert(p.run("b").isLeft)
    assert(p.run("ba").isLeft)

  test("Ex06.product — 기본 product 와 동일한 결과")(
    genChar ** genChar
  ):
    case a ** b =>
      if a != b then
        val pa = P.char(a)
        val pb = P.char(b)
        val s = s"$a$b"
        val fail = s"$a$a"
        val viaFlatMap = Ex06.product(P)(pa, pb)
        val viaBuiltin = pa.product(pb)
        assertEquals(viaFlatMap.run(s), viaBuiltin.run(s))
        assertEquals(viaFlatMap.run(fail).isLeft, viaBuiltin.run(fail).isLeft)

  test("Ex06.map2 — 두 파서 결과에 f 적용")(Gen.unit(())): _ =>
    val p = Ex06.map2(P)(P.char('a'), P.char('b'))((a, b) => s"$a$b")
    assertEquals(p.run("ab"), Right("ab"))
    assert(p.run("ba").isLeft)
    assert(p.run("a").isLeft)

  test("Ex06.map2 — 기본 map2 와 동일한 결과")(
    genChar ** genChar
  ):
    case a ** b =>
      if a != b then
        val pa = P.char(a)
        val pb = P.char(b)
        val f: (Char, Char) => String = (x, y) => s"$x$y"
        val s = s"$a$b"
        val fail = s"$a$a"
        val viaFlatMap = Ex06.map2(P)(pa, pb)(f)
        val viaBuiltin = pa.map2(pb)(f)
        assertEquals(viaFlatMap.run(s), viaBuiltin.run(s))
        assertEquals(viaFlatMap.run(fail).isLeft, viaBuiltin.run(fail).isLeft)
