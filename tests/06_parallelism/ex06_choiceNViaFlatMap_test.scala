package ko.ch06

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import ko.common.Common.service
import Nonblocking.Par
import Nonblocking.Par.*
import TestHelpers.*

class Ex06Test extends PropSuite:
  import Ex06.choiceNViaFlatMap

  test("Ex06.choiceNViaFlatMap — 인덱스 Par 의 결과 위치의 Par 와 일치")(genParInt ** genListOfParString):
    case p ** ps =>
      val actual = choiceNViaFlatMap(p)(ps).run(service)
      val i = p.run(service) % ps.length
      val expected = ps(i).run(service)
      assertEquals(actual, expected)
