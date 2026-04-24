package ko.ch07

import ko.common.{Gen as CGen, PropSuite}
import ko.common.Gen.`**`
import ko.ch07.Gen.next
import TestHelpers.*

class Ex12Test extends PropSuite:
  import Ex05.{unit, boolean}
  import Ex12.list

  // 크기 n 을 넣으면 길이 n 의 List 를 뽑아야 한다.
  test("Ex12.list — SGen(n) 은 길이 n 인 리스트를 만든다")(
    CGen.choose(0, 20) ** genRNG
  ):
    case n ** rng =>
      val (xs, _) = boolean.list(n).next(rng)
      assertEquals(xs.length, n)

  // 원소는 기반 Gen 을 따른다 (unit Gen 기준으로 확인).
  test("Ex12.list — 원소가 기반 Gen 의 분포")(
    CGen.int ** CGen.choose(0, 20) ** genRNG
  ):
    case v ** n ** rng =>
      val (xs, _) = unit(v).list(n).next(rng)
      assertEquals(xs, scala.collection.immutable.List.fill(n)(v))
