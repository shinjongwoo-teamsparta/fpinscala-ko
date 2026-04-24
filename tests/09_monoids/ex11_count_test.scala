package ko.ch09

import ko.common.PropSuite
import ko.common.Common.genStringList

class Ex11Test extends PropSuite:
  import Ex11.count

  test("Ex11.count — 공백으로 구분된 단어 수")(genStringList.map(_.mkString(" "))): str =>
    val expected = if str.isEmpty then 0 else str.trim.split("\\s+").length
    assertEquals(count(str), expected)

  test("Ex11.count — 구체 문자열")(ko.common.Gen.unit(())): _ =>
    assertEquals(count(""), 0)
    assertEquals(count("   "), 0)
    assertEquals(count("hello"), 1)
    assertEquals(count("lorem ipsum dolor sit amet"), 5)
    assertEquals(count(" a  b  c "), 3)
