package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex02Test extends PropSuite:
  private val tm = Ex02.lazyListMonad
  import tm.*

  test("Ex02.lazyListMonad — unit 은 1원소 LazyList")(genInt): n =>
    assertEquals(tm.unit(n).toList, List(n))

  test("Ex02.lazyListMonad — flatMap")(genIntList): xs =>
    val f: Int => LazyList[Int] = i => LazyList(i, i)
    assertEquals(LazyList.from(xs).flatMap(f).toList, xs.flatMap(i => List(i, i)))

  test("Ex02.lazyListMonad — map")(genIntList): xs =>
    assertEquals(LazyList.from(xs).map(_ + 1).toList, xs.map(_ + 1))

  test("Ex02.lazyListMonad — map2")(genInt ** genInt):
    case a ** b =>
      assertEquals(LazyList(a).map2(LazyList(b))((_, _)).toList, List((a, b)))

  test("Ex02.lazyListMonad — 결합 법칙")(genIntList): xs =>
    val f: Int => LazyList[Int]    = i => LazyList(i, i + 1)
    val g: Int => LazyList[String] = i => LazyList(i.toString)
    val fa = LazyList.from(xs)
    assertEquals(
      fa.flatMap(f).flatMap(g).toList,
      fa.flatMap(a => f(a).flatMap(g)).toList
    )
