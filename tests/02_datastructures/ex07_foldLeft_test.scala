package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex07Test extends PropSuite:
  import Ex07.foldLeft

  test("Ex07.foldLeft — 문자열 누적")(genIntList): l =>
    assertEquals(
      foldLeft(l, "", _ + _.toString),
      listToSList(l).foldLeft("")(_ + _.toString),
    )
