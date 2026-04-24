package ko.ch05

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

import scala.annotation.tailrec

class Ex03Test extends PropSuite:
  import Ex03.{intDouble, doubleInt, double3}

  private val genCounter = Gen.choose(10, 100)
  private val isInInterval: Double => Boolean = d => 0 <= d && d < 1

  test("Ex03.intDouble — Double 쪽이 [0, 1) 구간")(genRNG ** genCounter):
    case rng ** counter =>
      assert(checkRND(rng, counter, intDouble, (_, d) => isInInterval(d)))

  test("Ex03.doubleInt — Double 쪽이 [0, 1) 구간")(genRNG ** genCounter):
    case rng ** counter =>
      assert(checkRND(rng, counter, doubleInt, (d, _) => isInInterval(d)))

  test("Ex03.double3 — 세 Double 모두 [0, 1) 이고 서로 다름")(genRNG ** genCounter):
    case rng ** counter =>
      val isCorrect: ((Double, Double, Double)) => Boolean =
        (d1, d2, d3) =>
          isInInterval(d1) && isInInterval(d2) && isInInterval(d3) &&
            d1 != d2 && d1 != d3 && d2 != d3
      assert(checkRND(rng, counter, double3, isCorrect))

  private def checkRND[A](rng: RNG, counter: Int, generate: RNG => (A, RNG), isCorrect: A => Boolean): Boolean =
    @tailrec
    def loop(rng: RNG, counter: Int, previousValue: Option[A] = None): Boolean =
      counter < 0 || {
        val (value, rng2) = generate(rng)
        if !isCorrect(value) then fail(s"The generated value '$value' is invalid.")
        else if previousValue.contains(value) then fail(s"The RNG generated two identical values in a row ('$value').")
        else loop(rng2, counter - 1, Some(value))
      }
    loop(rng, counter)
