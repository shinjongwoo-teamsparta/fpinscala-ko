package ko.ch01

import ko.common.*
import ko.common.Gen.`**`

class Ex03Test extends PropSuite:
  import Ex03.curry

  private lazy val mulCurry: Int => Int => Int =
    curry[Int, Int, Int]((a, b) => a * b)

  test("Ex03.curry — 곱셈 2-인수를 커링해도 결과 동일")(Gen.int ** Gen.int):
    case n ** m =>
      assertEquals(mulCurry(n)(m), n * m)
