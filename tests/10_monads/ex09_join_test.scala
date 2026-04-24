package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex09Test extends PropSuite:

  test("Ex09.join — Option[Option[_]] 은 flatten")(genInt): n =>
    val m = Ex01.optionMonad
    import m.*
    assertEquals(Some(Some(n)).join, Some(n))
    assertEquals((Some(None): Option[Option[Int]]).join, None)
    assertEquals((None: Option[Option[Int]]).join, None)

  test("Ex09.join — List[List[_]] 은 concat")(Gen.unit(())): _ =>
    val m = Ex03.listMonad
    import m.*
    assertEquals(List(List(1, 2), List(3), List(4, 5)).join, List(1, 2, 3, 4, 5))
    assertEquals(List.empty[List[Int]].join, Nil)

  test("Ex09.join — Id[Id[_]] 은 value 하나 벗김")(genInt): n =>
    val m = Id.idMonad
    import m.*
    assertEquals(Id(Id(n)).join, Id(n))

  test("Ex09.join — flatMap(identity) 와 동치 (Option)")(genInt): n =>
    val m = Ex01.optionMonad
    import m.*
    val ffa: Option[Option[Int]] = Some(Some(n))
    assertEquals(ffa.join, ffa.flatMap(identity))
