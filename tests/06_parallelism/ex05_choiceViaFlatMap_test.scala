package ko.ch06

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import ko.common.Common.service
import Nonblocking.Par
import Nonblocking.Par.*
import TestHelpers.*

class Ex05Test extends PropSuite:
  import Ex05.choiceViaFlatMap

  // 주의: 원본 시그니처는 (f, t) 순서. cond true → t, false → f 를 고른다.
  test("Ex05.choiceViaFlatMap — cond 에 따라 t/f 선택")(genParInt ** genParInt ** genParBoolean):
    case t ** f ** cond =>
      val actual = choiceViaFlatMap(cond)(f, t).run(service)
      val expected = if cond.run(service) then t.run(service) else f.run(service)
      assertEquals(actual, expected)
