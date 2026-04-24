package ko.ch08

import ko.common.{Gen, PropSuite}
import TestHelpers.*

class Ex07Test extends PropSuite:

  private val P = Reference
  import P.*

  test("Ex07.map — 결과 변환")(Gen.unit(())): _ =>
    val p = Ex07.map(P)(char('a'))(c => c.toString.toUpperCase)
    assertEquals(p.run("a"), Right("A"))
    assert(p.run("b").isLeft)
    assert(p.run("").isLeft)

  test("Ex07.map — identity 는 원본과 동일")(genChar): c =>
    val base = char(c)
    val mapped = Ex07.map(P)(base)(identity)
    assertEquals(mapped.run(c.toString), base.run(c.toString))

  test("Ex07.map — 기본 map 과 동일한 결과")(genChar): c =>
    val p = char(c)
    val f: Char => Int = _.toInt
    val viaFlatMap = Ex07.map(P)(p)(f)
    val viaBuiltin = p.map(f)
    assertEquals(viaFlatMap.run(c.toString), viaBuiltin.run(c.toString))
