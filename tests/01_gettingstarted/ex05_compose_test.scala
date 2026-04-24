package ko.ch01

import ko.common.*
import ko.common.Gen.`**`

class Ex05Test extends PropSuite:
  import Ex05.compose

  test("Ex05.compose — (b => n*b) ∘ (a => m*a) 는 a => n*m*a")(Gen.int ** Gen.int):
    case n ** m =>
      val aToC: Int => Int = compose[Int, Int, Int]((b: Int) => n * b, (a: Int) => m * a)
      assertEquals(aToC(1), n * m)
