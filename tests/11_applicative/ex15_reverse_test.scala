package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex15Test extends PropSuite:

  private val listT: Traverse[List] = new Traverse[List]:
    extension [A](as: List[A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[List[B]] =
        val g = summon[Applicative[G]]
        as.foldRight(g.unit(List[B]()))((a, acc) => f(a).map2(acc)(_ :: _))

  test("Ex15.reverse — List 를 뒤집는다")(genIntList): xs =>
    assertEquals(Ex15.reverse(listT)(xs), xs.reverse)

  test("Ex15.reverse — 두 번 뒤집으면 원본")(genIntList): xs =>
    assertEquals(Ex15.reverse(listT)(Ex15.reverse(listT)(xs)), xs)

  test("Ex15.reverse — 길이 보존")(genIntList): xs =>
    assertEquals(Ex15.reverse(listT)(xs).length, xs.length)
