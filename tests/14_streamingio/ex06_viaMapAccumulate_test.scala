package ko.ch14

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex06Test extends PropSuite:
  import Ex06.{countViaMapAccumulate, tallyViaMapAccumulate, slidingMeanViaMapAccumulate}

  test("Ex06.countViaMapAccumulate — Pull.count 와 동일한 출력")(genIntList): xs =>
    val p = Pull.fromList(xs)
    assertEquals(countViaMapAccumulate(p).toList, p.count.toList)

  test("Ex06.countViaMapAccumulate — 출력열은 0 부터 xs.length 까지")(genIntList): xs =>
    val expected = (0 to xs.length).toList
    assertEquals(countViaMapAccumulate(Pull.fromList(xs)).toList, expected)

  test("Ex06.tallyViaMapAccumulate [intAddition] — scanLeft(0)(+) 와 동치")(genIntList): xs =>
    given Monoid[Int] = Monoid.intAddition
    assertEquals(
      tallyViaMapAccumulate(Pull.fromList(xs)).toList,
      xs.scanLeft(0)(_ + _),
    )

  test("Ex06.tallyViaMapAccumulate [stringConcat]")(genIntList): xs =>
    given Monoid[String] = Monoid.stringConcat
    val ss = xs.map(_.toString)
    assertEquals(
      tallyViaMapAccumulate(Pull.fromList(ss)).toList,
      ss.scanLeft("")(_ + _),
    )

  // slidingMeanViaMapAccumulate — Ex05 와 직접 비교
  private def slidingMeanSpec(xs: List[Int], n: Int): List[Double] =
    val out = List.newBuilder[Double]
    var window = collection.immutable.Queue.empty[Int]
    xs.foreach: x =>
      window = if window.size < n then window :+ x else window.tail :+ x
      out += window.sum / window.size.toDouble
    out.result

  test("Ex06.slidingMeanViaMapAccumulate — Ex05.slidingMean 과 동치")(genIntList ** genSmallPositive):
    case xs ** n =>
      assertEquals(
        slidingMeanViaMapAccumulate(Pull.fromList(xs), n).toList,
        slidingMeanSpec(xs, n),
      )
