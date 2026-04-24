package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex17Test extends PropSuite:

  private val listT: Traverse[List] = new Traverse[List]:
    extension [A](as: List[A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[List[B]] =
        val g = summon[Applicative[G]]
        as.foldRight(g.unit(List[B]()))((a, acc) => f(a).map2(acc)(_ :: _))

  private val optT: Traverse[Option] = new Traverse[Option]:
    extension [A](oa: Option[A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[Option[B]] =
        oa match
          case Some(a) => f(a).map(Some(_))
          case None    => summon[Applicative[G]].unit(None)

  private given O: Applicative[Option] = Applicative.optionMonad

  // List ∘ Option.
  private given LO: Traverse[[x] =>> List[Option[x]]] = Ex17.compose(listT, optT)

  test("Ex17.compose — List[Option] traverse, 모두 Some")(genIntList): xs =>
    val in: List[Option[Int]] = xs.map(Some(_))
    val r = in.traverse(x => Some(x * 2): Option[Int])
    assertEquals(r, Some(xs.map(x => Some(x * 2))))

  test("Ex17.compose — 안쪽 None 은 f 호출 없이 통과")(genIntList): xs =>
    if xs.nonEmpty then
      val in: List[Option[Int]] = xs.map(Some(_)).updated(0, None)
      val r = in.traverse(x => Some(x + 1): Option[Int])
      // 안쪽 None 은 f 없이 통과 → Some(List(None, Some(...), ...))
      assert(r.isDefined)

  test("Ex17.compose — f 가 None 을 내면 전체 None")(genIntList): xs =>
    if xs.nonEmpty then
      val in: List[Option[Int]] = xs.map(Some(_))
      val r = in.traverse(_ => None: Option[Int])
      assertEquals(r, None)
