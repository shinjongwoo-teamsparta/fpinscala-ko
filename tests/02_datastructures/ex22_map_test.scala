package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex22Test extends PropSuite:
  test("Ex22.map — 각 잎을 문자열화한 결과가 평탄화 비교와 일치")(genIntTree): t =>
    assertEquals(
      treeToSList(t.map(_.toString)),
      treeToSList(t).map(_.map(_.toString)),
    )
