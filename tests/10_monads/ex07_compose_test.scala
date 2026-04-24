package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex07Test extends PropSuite:

  test("Ex07.compose — Option")(genInt): n =>
    val m = Ex01.optionMonad
    val f: Int => Option[Int]    = i => Some(i + 1)
    val g: Int => Option[String] = i => Some(i.toString)
    val fg = m.compose(f, g)
    assertEquals(fg(n), Some((n + 1).toString))

  test("Ex07.compose — 결합 법칙 (Option)")(genInt): n =>
    val m = Ex01.optionMonad
    val f: Int => Option[Int]      = i => Some(i + 1)
    val g: Int => Option[Int]      = i => Some(i * 2)
    val h: Int => Option[String]   = i => Some(i.toString)
    val left  = m.compose(m.compose(f, g), h)
    val right = m.compose(f, m.compose(g, h))
    assertEquals(left(n), right(n))

  test("Ex07.compose — 항등 (Option)")(genInt): n =>
    val m = Ex01.optionMonad
    val f: Int => Option[Int] = i => Some(i + 1)
    // compose(f, unit) == f  그리고  compose(unit, f) == f
    assertEquals(m.compose(f, m.unit(_))(n), f(n))
    assertEquals(m.compose[Int, Int, Int](m.unit(_), f)(n), f(n))

  test("Ex07.compose — List")(genIntList): xs =>
    val m = Ex03.listMonad
    val f: Int => List[Int]    = i => List(i, i + 1)
    val g: Int => List[String] = i => List(i.toString)
    val fg = m.compose(f, g)
    // xs.flatMap(fg) == xs.flatMap(f).flatMap(g) 와 같다.
    assertEquals(xs.flatMap(fg), xs.flatMap(f).flatMap(g))
