package ko.ch14

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import Stream.toStream
import TestHelpers.*

class Ex02Test extends PropSuite:
  import Ex02.iterate

  // iterate 는 무한 스트림이므로 take 로 잘라서만 검증한다.
  test("Ex02.iterate — take n 이 List.iterate 와 동치 (+1)")(Gen.int ** genSmallPositive):
    case seed ** n =>
      val p = iterate(seed)(_ + 1)
      val taken = p.take(n).void.toStream.toList
      assertEquals(taken, List.iterate(seed, n)(_ + 1))

  test("Ex02.iterate — take n 이 List.iterate 와 동치 (*2)")(genSmallPositive ** genSmallPositive):
    case seed ** n =>
      val p = iterate(seed)(_ * 2)
      val taken = p.take(n).void.toStream.toList
      assertEquals(taken, List.iterate(seed, n)(_ * 2))

  test("Ex02.iterate — take 0 은 빈 출력")(Gen.int): seed =>
    assertEquals(iterate(seed)(_ + 1).take(0).void.toStream.toList, List.empty[Int])
