package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex03Test extends PropSuite:
  private val tm = Ex03.listMonad
  import tm.*

  test("Ex03.listMonad — unit 은 1원소 List")(genInt): n =>
    assertEquals(tm.unit(n), List(n))

  test("Ex03.listMonad — flatMap concat")(genIntList): xs =>
    val f: Int => List[Int] = i => List(i, i)
    assertEquals(xs.flatMap(f), xs.flatMap(i => List(i, i)))

  test("Ex03.listMonad — map")(genIntList): xs =>
    assertEquals(xs.map(_ * 2), xs.map(i => i * 2))

  test("Ex03.listMonad — map2 은 데카르트 곱")(Gen.unit(())): _ =>
    val out = List(1, 2).map2(List("a", "b"))((_, _))
    assertEquals(out, List((1, "a"), (1, "b"), (2, "a"), (2, "b")))

  test("Ex03.listMonad — 결합 법칙")(genIntList): xs =>
    val f: Int => List[Int]    = i => List(i, i + 1)
    val g: Int => List[String] = i => List(i.toString)
    assertEquals(xs.flatMap(f).flatMap(g), xs.flatMap(a => f(a).flatMap(g)))
