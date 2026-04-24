package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex16Test extends PropSuite:
  import Ex16.flatMap

  test("Ex16.flatMap — 각 원소를 두 번 복제")(genIntList): l =>
    assertEquals(
      flatMap(l, a => List(a, a)),
      sListToList(listToSList(l).flatMap(a => SList(a, a))),
    )
