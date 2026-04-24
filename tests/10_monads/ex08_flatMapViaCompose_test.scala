package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex08Test extends PropSuite:

  test("Ex08.flatMapViaCompose — Option 에서 flatMap 과 일치")(genInt): n =>
    val m = Ex01.optionMonad
    import m.*
    val fa: Option[Int] = Some(n)
    val f: Int => Option[Boolean] = i => Some(i % 2 == 0)
    assertEquals(fa.flatMapViaCompose(f), Some(n % 2 == 0))

  test("Ex08.flatMapViaCompose — List")(genIntList): xs =>
    val m = Ex03.listMonad
    import m.*
    val f: Int => List[Int] = i => List(i, -i)
    assertEquals(xs.flatMapViaCompose(f), xs.flatMap(i => List(i, -i)))

  test("Ex08.flatMapViaCompose — None")(Gen.unit(())): _ =>
    val m = Ex01.optionMonad
    import m.*
    val fa: Option[Int] = None
    val f: Int => Option[Int] = i => Some(i + 1)
    assertEquals(fa.flatMapViaCompose(f), None)
