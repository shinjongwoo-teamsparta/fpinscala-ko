package ko.ch06

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import ko.common.Common.service
import Nonblocking.Par
import Nonblocking.Par.*
import TestHelpers.*

class Ex03Test extends PropSuite:
  import Ex03.choiceMap

  test("Ex03.choiceMap — key Par 의 결과로 맵에서 고른 Par 와 동일")(genMapKeyPar ** genMap):
    case keyPar ** m =>
      val actual = choiceMap(keyPar)(m).run(service)
      val key = keyPar.run(service)
      val expected = m(key).run(service)
      assertEquals(actual, expected)
