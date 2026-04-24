package ko.ch09

import ko.common.PropSuite
import ko.common.Common.genBooleanList

class Ex07Test extends PropSuite:
  import Ex01.intAddition
  import Ex07.foldMapV

  private def trueCounter(b: Boolean): Int = if b then 1 else 0
  private def trueCounter(list: Seq[Boolean]): Int = list.count(identity)

  test("Ex07.foldMapV — Boolean IndexedSeq 합산")(genBooleanList): list =>
    assertEquals(
      foldMapV(list.toIndexedSeq, intAddition)(trueCounter),
      trueCounter(list)
    )
