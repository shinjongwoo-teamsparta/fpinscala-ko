package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex09Test extends PropSuite:
  import Ex09.reverse

  test("Ex09.reverse")(genIntList): l =>
    assertEquals(reverse(l), sListToList(listToSList(l).reverse))
