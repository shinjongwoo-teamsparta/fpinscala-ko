package ko.ch07

import ko.common.{Gen as CGen, PropSuite}
import ko.common.Gen.`**`
import ko.ch07.Gen.next
import TestHelpers.*

class Ex10Test extends PropSuite:
  import Ex05.unit
  import Ex10.unsized

  // unsized 가 만드는 SGen 은 크기를 바꿔도 내부 Gen 이 그대로여야 한다.
  test("Ex10.unsized — 어떤 n 이든 같은 Gen")(CGen.int ** CGen.choose(0, 30) ** genRNG):
    case v ** n ** rng =>
      val sg = unit(v).unsized
      val (a0, _) = sg(n).next(rng)
      val (a1, _) = sg(n + 5).next(rng)
      assertEquals(a0, v)
      assertEquals(a1, v)
