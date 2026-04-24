package ko.ch09

import ko.common.PropSuite
import ko.common.Common.genBooleanList

class Ex06Test extends PropSuite:
  import Ex06.{foldRight, foldLeft}

  private def trueCounter(b: Boolean): Int = if b then 1 else 0
  private def trueCounter(list: Seq[Boolean]): Int = list.count(identity)

  test("Ex06.foldRight")(genBooleanList): list =>
    assertEquals(
      foldRight(list)(0)((b, acc) => trueCounter(b) + acc),
      trueCounter(list)
    )

  test("Ex06.foldLeft")(genBooleanList): list =>
    assertEquals(
      foldLeft(list)(0)((acc, b) => trueCounter(b) + acc),
      trueCounter(list)
    )
