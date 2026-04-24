package ko.ch06

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import ko.common.Common.service
import Nonblocking.Par
import Nonblocking.Par.*
import TestHelpers.*

class Ex09Test extends PropSuite:
  import Ex09.flatMapViaJoin

  test("Ex09.flatMapViaJoin — p 결과를 f 로 연결한 Par 의 run 과 동일")(genMapKeyPar ** genMap):
    case keyPar ** m =>
      val actual = flatMapViaJoin(keyPar)(m).run(service)
      val key = keyPar.run(service)
      val expected = m(key).run(service)
      assertEquals(actual, expected)
