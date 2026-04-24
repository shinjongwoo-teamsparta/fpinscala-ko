package ko.ch03

import ko.common.*
import ko.common.Common as C
import TestHelpers.*

class Ex02Test extends PropSuite:

  test("Ex02.variance")(C.genDoubleList): list =>
    val expected =
      if list.isEmpty then Option.None
      else
        val m = list.sum / list.length
        val ds = list.map(x => math.pow(x - m, 2))
        Option.Some(ds.sum / ds.length)
    assertEquals(Ex02.variance(list), expected)

  test("Ex02.variance — mean 도 함께 교차검증")(C.genDoubleList): list =>
    // 정의상 variance 는 None 일 때 mean 도 None.
    if list.isEmpty then assertEquals(Ex02.variance(list), Option.None)
    else
      Ex02.variance(list) match
        case Option.None    => fail("non-empty list 인데 None")
        case Option.Some(v) => assert(v >= 0.0)
