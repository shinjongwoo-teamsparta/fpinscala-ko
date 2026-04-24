package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex17Test extends PropSuite:
  import Ex17.filterViaFlatMap

  test("Ex17.filterViaFlatMap — 짝수만")(genIntList): l =>
    assertEquals(
      filterViaFlatMap(l, _ % 2 == 0),
      sListToList(listToSList(l).filter(_ % 2 == 0)),
    )
