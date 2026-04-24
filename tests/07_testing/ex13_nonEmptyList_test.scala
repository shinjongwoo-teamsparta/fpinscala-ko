package ko.ch07

import ko.common.{Gen as CGen, PropSuite}
import ko.common.Gen.`**`
import ko.ch07.Gen.next
import TestHelpers.*

class Ex13Test extends PropSuite:
  import Ex05.boolean
  import Ex13.nonEmptyList

  // 양수 크기가 들어오면 그 길이 그대로.
  test("Ex13.nonEmptyList — n>=1 이면 길이 n")(
    CGen.choose(1, 20) ** genRNG
  ):
    case n ** rng =>
      val (xs, _) = boolean.nonEmptyList(n).next(rng)
      assertEquals(xs.length, n)

  // 0 이나 음수가 들어와도 빈 리스트가 아니어야 한다.
  test("Ex13.nonEmptyList — n<=0 이어도 비어 있지 않다")(genRNG): rng =>
    val (xs0, _) = boolean.nonEmptyList(0).next(rng)
    assert(xs0.nonEmpty, "n=0 produced empty list")
    val (xsNeg, _) = boolean.nonEmptyList(-3).next(rng)
    assert(xsNeg.nonEmpty, "n=-3 produced empty list")
