package ko.ch07

import ko.common.{Gen as CGen, PropSuite}
import ko.common.Gen.`**`
import ko.ch07.Gen.next
import TestHelpers.*

class Ex11Test extends PropSuite:
  import Ex05.unit
  import Ex10.unsized
  import Ex11.{map, flatMap}

  // SGen.map: 값 변환이 크기와 무관하게 일관적.
  test("Ex11.SGen.map — 값 변환이 작동")(CGen.int ** CGen.choose(0, 10) ** genRNG):
    case v ** n ** rng =>
      val sg = unit(v).unsized.map(_ + 1)
      val (a, _) = sg(n).next(rng)
      assertEquals(a, v + 1)

  // SGen.flatMap: 크기 인자 n 이 내부 SGen 에도 그대로 전달된다.
  test("Ex11.SGen.flatMap — 값이 flatMap 함수를 통해 흐른다")(
    CGen.int ** CGen.choose(0, 10) ** genRNG
  ):
    case v ** n ** rng =>
      val sg = unit(v).unsized.flatMap(i => unit(i * 2).unsized)
      val (a, _) = sg(n).next(rng)
      assertEquals(a, v * 2)
