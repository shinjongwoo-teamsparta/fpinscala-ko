package ko.ch07

import ko.common.{Gen as CGen, PropSuite}
import ko.common.Common.genShortNumber
import ko.common.Gen.`**`
import ko.ch07.Gen.next
import TestHelpers.*

class Ex04Test extends PropSuite:
  import Ex04.choose

  // 범위 내에 들어오는지 한 번 샘플링해 확인.
  test("Ex04.choose — [start, stopExclusive) 범위를 벗어나지 않는다")(
    CGen.choose(-50, 50) ** CGen.choose(1, 100) ** genRNG
  ):
    case start ** width ** rng =>
      val stop = start + width
      val (k, _) = choose(start, stop).next(rng)
      assert(start <= k && k < stop, s"$k not in [$start, $stop)")

  // 여러 번 뽑아도 전부 범위 안에 있어야 한다.
  test("Ex04.choose — 연속 샘플 모두 범위 내")(
    CGen.choose(-50, 50) ** CGen.choose(1, 100) ** genRNG
  ):
    case start ** width ** rng =>
      val stop = start + width
      val xs = sampleN(choose(start, stop), 100, rng)
      assert(xs.forall(k => start <= k && k < stop), s"out-of-range samples: $xs")

  // 같은 RNG 에서 충분히 돌리면 실제로 범위 전체에 걸쳐 분포가 생긴다.
  // (너무 강한 조건이 아니라, 최소한 하나의 값은 중앙선 아래, 하나는 위에.)
  test("Ex04.choose — 분포가 한쪽으로 쏠리지 않는다 (sanity)")(genRNG): rng =>
    val xs = sampleN(choose(0, 100), 200, rng)
    assert(xs.exists(_ < 50), "all samples ≥ 50")
    assert(xs.exists(_ >= 50), "all samples < 50")
