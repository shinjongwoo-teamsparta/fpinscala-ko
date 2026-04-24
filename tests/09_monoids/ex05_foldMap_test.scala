package ko.ch09

import ko.common.PropSuite
import ko.common.Common.genBooleanList

class Ex05Test extends PropSuite:
  import Ex01.intAddition
  import Ex05.foldMap

  private def trueCounter(b: Boolean): Int = if b then 1 else 0
  private def trueCounter(list: Seq[Boolean]): Int = list.count(identity)

  test("Ex05.foldMap — Boolean → 1/0 합산")(genBooleanList): list =>
    assertEquals(foldMap(list, intAddition)(trueCounter), trueCounter(list))
