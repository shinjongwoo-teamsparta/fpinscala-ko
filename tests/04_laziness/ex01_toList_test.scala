package ko.ch04

import ko.common.*
import TestHelpers.*

class Ex01Test extends PropSuite:
  test("Ex01.toList — LazyList(xs*).toList 는 xs 자체")(genIntList): list =>
    assertEquals(LazyList(list*).toList, list)
