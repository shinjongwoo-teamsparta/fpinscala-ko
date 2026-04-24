package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex11Test extends PropSuite:
  import Ex11.concat

  test("Ex11.concat")(genListOfIntLists): ll =>
    assertEquals(
      concat(ll),
      sListToList(listToSList(ll).flatMap(listToSList)),
    )
