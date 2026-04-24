package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex02Test extends PropSuite:
  import Ex02.setHead

  test("Ex02.setHead — Nil 은 예외")(Gen.unit(())): _ =>
    intercept[java.lang.Exception](setHead(List.Nil, 0))

  test("Ex02.setHead — Cons(_, xs) 의 head 를 교체")(genIntList): l =>
    l match
      case List.Nil         => ()
      case List.Cons(_, xs) =>
        assertEquals(setHead(List.Cons(-1, xs), 0), List.Cons(0, xs))
