package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex12Test extends PropSuite:
  import Ex12.incrementEach

  test("Ex12.incrementEach")(genIntList): l =>
    assertEquals(incrementEach(l), sListToList(listToSList(l).map(_ + 1)))
