package ko.ch06

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import ko.common.Common.service
import Nonblocking.Par
import Nonblocking.Par.*
import TestHelpers.*

class Ex04Test extends PropSuite:
  import Ex04.chooser

  test("Ex04.chooser — p 결과를 key 로 골라낸 Par 와 일치")(genMapKeyPar ** genMap):
    case keyPar ** m =>
      val actual = chooser(keyPar)(m).run(service)
      val key = keyPar.run(service)
      val expected = m(key).run(service)
      assertEquals(actual, expected)
