package ko.ch07

import ko.common.{Gen as CGen, PropSuite}
import ko.common.Gen.`**`
import ko.ch07.Gen.next
import TestHelpers.*

class Ex07Test extends PropSuite:
  import Ex05.unit
  import Ex07.union

  // union 은 두 Gen 중 하나를 뽑는다. 큰 표본에서 양쪽 모두 출현해야 한다.
  test("Ex07.union — 두 Gen 모두에서 값이 나온다")(CGen.int ** CGen.int ** genRNG):
    case a ** b ** rng =>
      // a == b 면 의미가 없으니 분포 검사를 건너뛴다.
      if a == b then ()
      else
        val g = union(unit(a), unit(b))
        val xs = sampleN(g, 200, rng)
        assert(xs.contains(a), s"union never produced $a")
        assert(xs.contains(b), s"union never produced $b")

  // 50:50 근처인지 sanity 검사. 분포 쏠림 허용 폭을 크게 잡는다.
  test("Ex07.union — 대략 50:50 에 가까운 분포")(genRNG): rng =>
    val g = union(unit(0), unit(1))
    val xs = sampleN(g, 400, rng)
    val ones = xs.count(_ == 1)
    // 0.25 ~ 0.75 사이면 통과.
    assert(ones >= 100 && ones <= 300, s"ones count = $ones out of 400")
