package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex06Test extends PropSuite:

  test("Ex06.filterM — Option 으로 짝수만 추림")(genIntList): xs =>
    val out = Ex01.optionMonad.filterM(xs)(i => Some(i % 2 == 0))
    assertEquals(out, Some(xs.filter(_ % 2 == 0)))

  test("Ex06.filterM — 조건이 None 이면 전체가 None")(genIntList): xs =>
    val out = Ex01.optionMonad.filterM(xs)(_ => None)
    val expected = if xs.isEmpty then Some(Nil) else None
    assertEquals(out, expected)

  test("Ex06.filterM — List 로 powerset 생성")(Gen.unit(())): _ =>
    val out = Ex03.listMonad.filterM(List(1, 2, 3))(_ => List(true, false))
    assertEquals(out.toSet.size, 8)
    assert(out.contains(Nil))
    assert(out.contains(List(1, 2, 3)))

  test("Ex06.filterM — Id 는 단순 filter 와 동치")(genIntList): xs =>
    val out = Id.idMonad.filterM(xs)(i => Id(i > 0))
    assertEquals(out, Id(xs.filter(_ > 0)))
