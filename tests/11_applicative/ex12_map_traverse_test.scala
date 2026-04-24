package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex12Test extends PropSuite:

  private given F: Applicative[Option] = Applicative.optionMonad
  private given T: Traverse[[x] =>> Map[String, x]] = Ex12.mapTraverse[String]

  test("Ex12.mapTraverse — 모두 Some")(genStringIntMap): m =>
    val r = m.traverse(x => Some(x + 1): Option[Int])
    assertEquals(r, Some(m.view.mapValues(_ + 1).toMap))

  test("Ex12.mapTraverse — 하나라도 None 이면 None")(genStringIntMap): m =>
    if m.nonEmpty then
      val r = m.traverse(_ => None: Option[Int])
      assertEquals(r, None)

  test("Ex12.mapTraverse — 빈 Map")(Gen.unit(())): _ =>
    val m: Map[String, Int] = Map.empty
    val r = m.traverse(x => Some(x + 1): Option[Int])
    assertEquals(r, Some(Map.empty[String, Int]))
