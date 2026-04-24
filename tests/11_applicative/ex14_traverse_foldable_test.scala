package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex14Test extends PropSuite:

  // List Traverse 를 간단히 주입.
  private val listT: Traverse[List] = new Traverse[List]:
    extension [A](as: List[A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[List[B]] =
        val g = summon[Applicative[G]]
        as.foldRight(g.unit(List[B]()))((a, acc) => f(a).map2(acc)(_ :: _))

  test("Ex14.foldLeft — 일반 foldLeft 와 동치 (덧셈)")(genIntList): xs =>
    assertEquals(Ex14.foldLeft(listT)(xs)(0)(_ + _), xs.sum)

  test("Ex14.foldLeft — 문자열 누적, 순서 검증")(genIntList): xs =>
    val expected = xs.foldLeft("")((acc, x) => acc + "," + x.toString)
    assertEquals(Ex14.foldLeft(listT)(xs)("")((acc, x) => acc + "," + x.toString), expected)

  test("Ex14.toList — List 는 자기 자신")(genIntList): xs =>
    assertEquals(Ex14.toList(listT)(xs), xs)
