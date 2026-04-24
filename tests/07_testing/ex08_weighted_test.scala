package ko.ch07

import ko.common.{Gen as CGen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex08Test extends PropSuite:
  import Ex05.unit
  import Ex08.weighted

  // w1=0 이면 전부 g2 쪽에서만 나온다.
  test("Ex08.weighted — w1=0 이면 전부 g2")(CGen.int ** CGen.int ** genRNG):
    case a ** b ** rng =>
      if a == b then ()
      else
        val g = weighted((unit(a), 0.0), (unit(b), 1.0))
        val xs = sampleN(g, 100, rng)
        assert(xs.forall(_ == b), s"w1=0 but produced $a: $xs")

  // w2=0 이면 전부 g1 쪽에서만 나온다.
  test("Ex08.weighted — w2=0 이면 전부 g1")(CGen.int ** CGen.int ** genRNG):
    case a ** b ** rng =>
      if a == b then ()
      else
        val g = weighted((unit(a), 1.0), (unit(b), 0.0))
        val xs = sampleN(g, 100, rng)
        assert(xs.forall(_ == a), s"w2=0 but produced $b: $xs")

  // 1:3 비율이면 대략 25%:75% 가 나와야 한다.
  test("Ex08.weighted — 1:3 비율 sanity")(genRNG): rng =>
    val g = weighted((unit(0), 1.0), (unit(1), 3.0))
    val xs = sampleN(g, 400, rng)
    val zeros = xs.count(_ == 0)
    // 이론 기댓값 100. 50 ~ 180 정도면 통과 (편향 허용폭).
    assert(zeros >= 50 && zeros <= 180, s"zeros count = $zeros (expected ~100)")
