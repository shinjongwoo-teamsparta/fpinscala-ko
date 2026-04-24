package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex15Test extends PropSuite:
  import Ex15.filter

  test("Ex15.filter — 짝수만 남긴다")(genIntList): l =>
    assertEquals(
      filter(l, _ % 2 == 0),
      sListToList(listToSList(l).filter(_ % 2 == 0)),
    )
