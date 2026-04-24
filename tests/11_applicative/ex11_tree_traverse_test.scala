package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex11Test extends PropSuite:

  private given F: Applicative[Option] = Applicative.optionMonad
  private given T: Traverse[Tree] = Ex11.treeTraverse

  test("Ex11.treeTraverse — 모든 원소 Some 이면 Some(tree)")(genIntTree): t =>
    val r = t.traverse(x => Some(x + 1): Option[Int])
    r match
      case Some(t2) => assertEquals(flatten(t2), flatten(t).map(_ + 1))
      case None     => fail("should be Some")

  test("Ex11.treeTraverse — f 가 한 번이라도 None 이면 전체 None")(genIntTree): t =>
    val r = t.traverse(_ => None: Option[Int])
    assertEquals(r, None)

  private def flatten[A](t: Tree[A]): List[A] =
    t.head :: t.tail.flatMap(flatten)
