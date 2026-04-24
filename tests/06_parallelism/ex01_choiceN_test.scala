package ko.ch06

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import ko.common.Common.service
import Nonblocking.Par
import Nonblocking.Par.*
import TestHelpers.*

class Ex01Test extends PropSuite:
  import Ex01.choiceN

  test("Ex01.choiceN — p 가 내놓는 인덱스의 Par 결과와 일치")(genParInt ** genListOfParString):
    case p ** ps =>
      val actual = choiceN(p)(ps).run(service)
      val i = p.run(service) % ps.length
      val expected = ps(i).run(service)
      assertEquals(actual, expected)
