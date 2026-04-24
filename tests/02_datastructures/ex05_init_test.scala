package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex05Test extends PropSuite:
  import Ex05.init

  test("Ex05.init — Nil 은 예외")(Gen.unit(())): _ =>
    intercept[java.lang.Exception](init(List.Nil))

  test("Ex05.init — 비어있지 않은 리스트는 끝 원소 하나 제거")(genIntList): l =>
    l match
      case List.Nil => ()
      case _        => assertEquals(init(l), sListToList(listToSList(l).init))
