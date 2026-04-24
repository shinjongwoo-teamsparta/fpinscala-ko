package ko.ch05

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

import scala.annotation.tailrec

class Ex02Test extends PropSuite:
  import Ex02.double

  private val genCounter = Gen.choose(10, 100)
  private val isInInterval: Double => Boolean = d => 0 <= d && d < 1

  // 연속 샘플이 모두 [0, 1) 에 들고 두 번 연속 같은 값이 나오지 않음.
  test("Ex02.double — [0, 1) 연속 샘플 검증")(genRNG ** genCounter):
    case rng ** counter =>
      assert(checkRND(rng, counter, double, isInInterval))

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
