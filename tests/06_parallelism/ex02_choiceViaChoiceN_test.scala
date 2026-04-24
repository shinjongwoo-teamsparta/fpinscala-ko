package ko.ch06

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import ko.common.Common.service
import Nonblocking.Par
import Nonblocking.Par.*
import TestHelpers.*

class Ex02Test extends PropSuite:
  import Ex02.choiceViaChoiceN

  test("Ex02.choiceViaChoiceN — cond true/false 에 따라 t/f 선택")(genParInt ** genParInt ** genParBoolean):
    case t ** f ** cond =>
      val actual = choiceViaChoiceN(cond)(t, f).run(service)
      val expected = if cond.run(service) then t.run(service) else f.run(service)
      assertEquals(actual, expected)
