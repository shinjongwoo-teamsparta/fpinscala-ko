package ko.ch06

import ko.common.PropSuite
import ko.common.Common.service
import Nonblocking.Par
import Nonblocking.Par.*
import TestHelpers.*

class Ex08Test extends PropSuite:
  import Ex08.joinViaFlatMap

  test("Ex08.joinViaFlatMap — 두 번 run 과 동일한 결과")(genParParString): p =>
    val actual = joinViaFlatMap(p).run(service)
    val expected = p.run(service).run(service)
    assertEquals(actual, expected)
