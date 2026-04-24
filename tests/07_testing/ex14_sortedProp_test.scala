package ko.ch07

import ko.common.PropSuite
import ko.common.Gen as CGen
import ko.ch07.Prop.Result.*
import TestHelpers.*

class Ex14Test extends PropSuite:
  import Ex09.check

  // sortedProp 은 표준 `List.sorted` 에 대해 항상 통과해야 한다.
  // (즉, sortedProp.check() 가 Falsified 가 아니어야 한다.)
  test("Ex14.sortedProp — 표준 List.sorted 는 속성을 만족한다")(genRNG): rng =>
    val result = Ex14.sortedProp.check(rng = rng)
    assert(!result.isFalsified, s"sortedProp unexpectedly falsified: $result")
