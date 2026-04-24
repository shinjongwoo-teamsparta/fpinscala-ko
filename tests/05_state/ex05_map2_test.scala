package ko.ch05

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

import scala.annotation.tailrec

class Ex05Test extends PropSuite:
  import Ex05.map2
  import Ex02.double

  private val genCounter = Gen.choose(10, 100)
  private val isInInterval: Double => Boolean = d => 0 <= d && d < 1

  // map2(double, double) 로 만든 쌍 — 둘 다 [0,1) 이고 서로 다른 값.
  test("Ex05.map2 — 두 Rand 를 이어 붙여도 같은 RNG 에 대해 서로 다른 값")(genRNG ** genCounter):
    case rng ** counter =>
      val randC = map2(double, double)((d1, d2) => (d1, d2))
      assert(checkRND(rng, counter, randC, (d1, d2) => isInInterval(d1) && isInInterval(d2) && d1 != d2))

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
