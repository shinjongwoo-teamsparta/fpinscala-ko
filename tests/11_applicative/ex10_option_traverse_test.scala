package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex10Test extends PropSuite:

  private given F: Applicative[Option] = Applicative.optionMonad
  private given T: Traverse[Option] = Ex10.optionTraverse

  test("Ex10.optionTraverse — None")(Gen.unit(())): _ =>
    val oa: Option[Int] = None
    val r = oa.traverse(x => Some(x + 1): Option[Int])
    assertEquals(r, Some(None))

  test("Ex10.optionTraverse — Some(a) 와 Some 결과")(genSmallInt): a =>
    val oa: Option[Int] = Some(a)
    val r = oa.traverse(x => Some(x + 1): Option[Int])
    assertEquals(r, Some(Some(a + 1)))

  test("Ex10.optionTraverse — Some(a) 와 None 결과")(genSmallInt): a =>
    val oa: Option[Int] = Some(a)
    val r = oa.traverse(_ => None: Option[Int])
    assertEquals(r, None)
