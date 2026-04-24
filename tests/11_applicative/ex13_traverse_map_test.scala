package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex13Test extends PropSuite:

  // List 의 Traverse 를 직접 주입. (Ex09 의존을 피하기 위해.)
  private val listT: Traverse[List] = new Traverse[List]:
    extension [A](as: List[A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[List[B]] =
        val g = summon[Applicative[G]]
        as.foldRight(g.unit(List[B]()))((a, acc) => f(a).map2(acc)(_ :: _))

  test("Ex13.map — List 위에서 일반 map 과 동치")(genIntList): xs =>
    assertEquals(Ex13.map(listT)(xs)(_ + 1), xs.map(_ + 1))

  test("Ex13.map — 항등 함수")(genIntList): xs =>
    assertEquals(Ex13.map(listT)(xs)(identity), xs)

  test("Ex13.map — 길이 보존")(genIntList): xs =>
    assertEquals(Ex13.map(listT)(xs)(_ * 2).length, xs.length)
