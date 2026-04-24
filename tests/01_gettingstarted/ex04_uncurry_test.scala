package ko.ch01

import ko.common.*
import ko.common.Gen.`**`

class Ex04Test extends PropSuite:
  import Ex04.uncurry

  private lazy val mulUncurry: (Int, Int) => Int =
    uncurry[Int, Int, Int]((a: Int) => (b: Int) => a * b)

  test("Ex04.uncurry — 커링된 곱셈을 2-인수로 되돌려도 결과 동일")(Gen.int ** Gen.int):
    case n ** m =>
      assertEquals(mulUncurry(n, m), n * m)
