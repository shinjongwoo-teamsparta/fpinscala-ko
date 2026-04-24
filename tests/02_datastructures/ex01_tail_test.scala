package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex01Test extends PropSuite:
  import Ex01.tail

  test("Ex01.tail — Nil 은 예외")(Gen.unit(())): _ =>
    intercept[java.lang.Exception](tail(List.Nil))

  test("Ex01.tail — Cons(x, xs) 의 tail 은 xs")(genIntList): l =>
    l match
      case List.Nil         => ()
      case List.Cons(x, xs) => assertEquals(tail(List.Cons(x, xs)), xs)
