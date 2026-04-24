package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex11Test extends PropSuite:

  test("Id.map — value 에 함수 적용")(genIntList): xs =>
    assertEquals(Id(xs).map(_.sum), Id(xs.sum))

  test("Id.flatMap — value 에 Id 반환 함수 적용")(genIntList): xs =>
    assertEquals(Id(xs).flatMap(ys => Id(ys.sum)), Id(xs.sum))

  test("Id.idMonad.unit")(genInt): n =>
    assertEquals(Id.idMonad.unit(n), Id(n))

  test("Id.idMonad — unit 의 flatMap 결합")(genInt): n =>
    val m = Id.idMonad
    import m.*
    val f: Int => Id[String] = i => Id(i.toString)
    assertEquals(Id(n).flatMap(f), f(n))

  test("Id.idMonad — monad 법칙 (map2)")(genInt ** genString):
    case n ** s =>
      val m = Id.idMonad
      import m.*
      assertEquals(Id(n).map2(Id(s))((_, _)), Id((n, s)))
