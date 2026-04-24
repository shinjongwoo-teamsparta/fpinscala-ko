package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex10Test extends PropSuite:

  test("Ex10.flatMapViaJoinAndMap — Option")(genInt): n =>
    val m = Ex01.optionMonad
    import m.*
    val fa: Option[Int] = Some(n)
    val f: Int => Option[Boolean] = i => Some(i % 2 == 0)
    assertEquals(fa.flatMapViaJoinAndMap(f), Some(n % 2 == 0))

  test("Ex10.flatMapViaJoinAndMap — List")(genIntList): xs =>
    val m = Ex03.listMonad
    import m.*
    val f: Int => List[Int] = i => List(i, -i)
    assertEquals(xs.flatMapViaJoinAndMap(f), xs.flatMap(i => List(i, -i)))

  test("Ex10.composeViaJoinAndMap — Option")(genInt): n =>
    val m = Ex01.optionMonad
    val f: Int => Option[Int]    = i => Some(i + 1)
    val g: Int => Option[String] = i => Some(i.toString)
    val fg = m.composeViaJoinAndMap(f, g)
    assertEquals(fg(n), Some((n + 1).toString))

  test("Ex10.composeViaJoinAndMap — compose 와 동치 (List)")(genInt): n =>
    val m = Ex03.listMonad
    val f: Int => List[Int]    = i => List(i, i + 1)
    val g: Int => List[String] = i => List(i.toString, (-i).toString)
    assertEquals(m.composeViaJoinAndMap(f, g)(n), m.compose(f, g)(n))
