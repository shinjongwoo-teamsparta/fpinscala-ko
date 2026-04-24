package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex23Test extends PropSuite:
  test("Ex23.fold — 잎 toString 을 _ + _ 로 결합하면 전체 concat")(genIntTree): t =>
    assertEquals(
      t.fold(_.toString, _ + _),
      treeToSList(t).flatMap(_.map(_.toString)).mkString,
    )
