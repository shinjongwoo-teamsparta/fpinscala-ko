package ko.ch08

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex02Test extends PropSuite:

  private val P = Reference

  test("Ex02.unbiasL — ((a, b), c) 를 (a, b, c) 로")(
    genChar ** genChar ** genChar
  ):
    case a ** b ** c =>
      assertEquals(Ex02.unbiasL(((a, b), c)), (a, b, c))

  test("Ex02.unbiasR — (a, (b, c)) 를 (a, b, c) 로")(
    genChar ** genChar ** genChar
  ):
    case a ** b ** c =>
      assertEquals(Ex02.unbiasR((a, (b, c))), (a, b, c))

  // 법칙 1: product 는 unbias 하면 결합적.
  //   ((a ** b) ** c).map(unbiasL) = (a ** (b ** c)).map(unbiasR)
  test("product 결합 법칙")(
    genChar ** genChar ** genChar
  ):
    case a ** b ** c =>
      if a != b && b != c && a != c then
        val pa = P.char(a)
        val pb = P.char(b)
        val pc = P.char(c)
        val success = s"$a$b$c"
        val failure = s"$a$a$a"
        val left = (pa.product(pb).product(pc)).map(Ex02.unbiasL)
        val right = pa.product(pb.product(pc)).map(Ex02.unbiasR)
        assertEquals(left.run(success), right.run(success))
        assertEquals(left.run(failure), right.run(failure))

  // 법칙 2: product 와 map 의 교환.
  //   a.map(f) ** b.map(g) = (a ** b).map { (x, y) => (f(x), g(y)) }
  test("product 와 map 의 상호작용")(
    genChar ** genChar
  ):
    case a ** b =>
      if a != b then
        val pa = P.char(a)
        val pb = P.char(b)
        val f: Char => String = c => s"$c$c"
        val g: Char => String = c => s"$c$c$c"
        val success = s"$a$b"
        val failure = s"$a$a"
        val productOfMap = pa.map(f).product(pb.map(g))
        val mapOfProduct = pa.product(pb).map((x, y) => (f(x), g(y)))
        assertEquals(productOfMap.run(success), mapOfProduct.run(success))
        assertEquals(productOfMap.run(failure), mapOfProduct.run(failure))
