package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex18Test extends PropSuite:

  private given optM: Monad[Option] = Applicative.optionMonad
  private given optT: Traverse[Option] = new Traverse[Option]:
    extension [A](oa: Option[A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[Option[B]] =
        oa match
          case Some(a) => f(a).map(Some(_))
          case None    => summon[Applicative[G]].unit(None)

  // Option[Option[A]] 에 대한 Monad.
  private lazy val MM: Monad[[x] =>> Option[Option[x]]] =
    Ex18.composeM[Option, Option](using optM, optM, optT)

  // Option 인트린식 flatMap 에 가려지지 않게 MM.compose 로 검증.
  private def fm[A, B](m: Option[Option[A]])(f: A => Option[Option[B]]): Option[Option[B]] =
    val pipe: A => Option[Option[B]] = MM.compose[A, A, B](a => MM.unit(a), f)
    m match
      case Some(Some(a)) => pipe(a)
      case Some(None)    => Some(None)
      case None          => None

  test("Ex18.composeM — unit")(genSmallInt): a =>
    assertEquals(MM.unit(a), Some(Some(a)))

  test("Ex18.composeM — compose 로 본 flatMap 정상 케이스")(genSmallInt): a =>
    val f: Int => Option[Option[Int]] = x => Some(Some(x + 1))
    val pipe = MM.compose[Int, Int, Int](x => MM.unit(x), f)
    assertEquals(pipe(a), Some(Some(a + 1)))

  test("Ex18.composeM — compose 중간 안쪽 None 이면 Some(None)")(genSmallInt): a =>
    val f: Int => Option[Option[Int]] = _ => Some(None)
    val g: Int => Option[Option[Int]] = x => Some(Some(x + 1))
    val pipe = MM.compose[Int, Int, Int](f, g)
    assertEquals(pipe(a), Some(None))

  test("Ex18.composeM — compose 중간 바깥 None 이면 None")(genSmallInt): a =>
    val f: Int => Option[Option[Int]] = _ => None
    val g: Int => Option[Option[Int]] = x => Some(Some(x + 1))
    val pipe = MM.compose[Int, Int, Int](f, g)
    assertEquals(pipe(a), None)
