package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex16Test extends PropSuite:

  private val listT: Traverse[List] = new Traverse[List]:
    extension [A](as: List[A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[List[B]] =
        val g = summon[Applicative[G]]
        as.foldRight(g.unit(List[B]()))((a, acc) => f(a).map2(acc)(_ :: _))

  private val O: Applicative[Option] = Applicative.optionMonad

  test("Ex16.fuse — 두 Option traverse 를 한 번에")(genIntList): xs =>
    given Applicative[Option] = O
    val f: Int => Option[Int] = x => Some(x + 1)
    val g: Int => Option[Int] = x => Some(x * 2)
    val (mf, ng) = Ex16.fuse(listT)(xs)(f, g)
    assertEquals(mf, Some(xs.map(_ + 1)))
    assertEquals(ng, Some(xs.map(_ * 2)))

  test("Ex16.fuse — 한쪽이 None 이면 그쪽만 None")(genIntList): xs =>
    given Applicative[Option] = O
    val f: Int => Option[Int] = x => Some(x + 1)
    val g: Int => Option[Int] = _ => None
    val (mf, ng) = Ex16.fuse(listT)(xs)(f, g)
    assertEquals(mf, Some(xs.map(_ + 1)))
    if xs.nonEmpty then assertEquals(ng, None)
    else assertEquals(ng, Some(List[Int]()))
