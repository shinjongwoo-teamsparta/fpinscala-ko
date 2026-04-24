package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex14Test extends PropSuite:
  import Ex14.map

  test("Ex14.map")(genIntList): l =>
    assertEquals(map(l, _ * 2), sListToList(listToSList(l).map(_ * 2)))
