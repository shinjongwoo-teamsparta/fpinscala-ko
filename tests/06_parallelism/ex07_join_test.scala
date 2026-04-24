package ko.ch06

import ko.common.PropSuite
import ko.common.Common.service
import Nonblocking.Par
import Nonblocking.Par.*
import TestHelpers.*

class Ex07Test extends PropSuite:
  import Ex07.join

  test("Ex07.join — Par[Par[A]] 를 평평히 편 결과는 두 번 run 한 것과 동일")(genParParString): p =>
    val actual = join(p).run(service)
    val expected = p.run(service).run(service)
    assertEquals(actual, expected)
