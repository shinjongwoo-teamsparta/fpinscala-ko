package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex13Test extends PropSuite:
  import Ex13.doubleToString

  test("Ex13.doubleToString")(genDoubleList): l =>
    assertEquals(doubleToString(l), sListToList(listToSList(l).map(_.toString)))
