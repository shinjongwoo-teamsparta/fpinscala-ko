package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex09Test extends PropSuite:

  private given F: Applicative[Option] = Applicative.optionMonad
  private given T: Traverse[List] = Ex09.listTraverse

  test("Ex09.listTraverse — 모든 원소가 Some")(genIntList): xs =>
    val r = xs.traverse(x => Some(x * 2): Option[Int])
    assertEquals(r, Some(xs.map(_ * 2)))

  test("Ex09.listTraverse — None 이 나오면 None")(genIntList): xs =>
    if xs.nonEmpty then
      val r = xs.traverse(_ => None: Option[Int])
      assertEquals(r, None)

  test("Ex09.listTraverse.sequence — via traverse")(genIntList): xs =>
    val os: List[Option[Int]] = xs.map(Some(_))
    val r = os.sequence
    assertEquals(r, Some(xs))
