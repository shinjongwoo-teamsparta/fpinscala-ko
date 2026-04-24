package ko.ch09

import ko.common.PropSuite
import ko.common.Common.genIntIndexedSeq

class Ex09Test extends PropSuite:
  import Ex09.ordered

  test("Ex09.ordered — 정렬 여부와 일치")(genIntIndexedSeq): ints =>
    assertEquals(ordered(ints), ints == ints.sorted)

  test("Ex09.ordered — 경계 케이스")(ko.common.Gen.unit(())): _ =>
    assertEquals(ordered(IndexedSeq.empty[Int]), true)
    assertEquals(ordered(IndexedSeq(7)), true)
    assertEquals(ordered(IndexedSeq(1, 2, 3)), true)
    assertEquals(ordered(IndexedSeq(1, 3, 2)), false)
    assertEquals(ordered(IndexedSeq(2, 2, 2)), true)
