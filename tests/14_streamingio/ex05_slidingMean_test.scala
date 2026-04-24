package ko.ch14

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex05Test extends PropSuite:
  import Ex05.slidingMean

  // 스펙: scala 표준 List 로 같은 의미를 직접 구현해 비교한다.
  private def slidingMeanSpec(xs: List[Int], n: Int): List[Double] =
    val out = List.newBuilder[Double]
    var window = collection.immutable.Queue.empty[Int]
    xs.foreach: x =>
      window = if window.size < n then window :+ x else window.tail :+ x
      out += window.sum / window.size.toDouble
    out.result

  test("Ex05.slidingMean — scan 형태의 창 평균과 동치")(genIntList ** genSmallPositive):
    case xs ** n =>
      val out = slidingMean(Pull.fromList(xs), n).toList
      assertEquals(out, slidingMeanSpec(xs, n))

  test("Ex05.slidingMean — 빈 입력은 출력 없음")(genSmallPositive): n =>
    assertEquals(slidingMean(Pull.fromList(List.empty[Int]), n).toList, List.empty[Double])

  test("Ex05.slidingMean — 원소 수가 n 미만이면 창이 늘어나며 평균이 바뀐다")(Gen.unit(())): _ =>
    val out = slidingMean(Pull.fromList(List(2, 4, 6, 8)), 3).toList
    assertEquals(out, List(2.0, 3.0, 4.0, 6.0))
