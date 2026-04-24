package ko.ch05

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

import scala.annotation.tailrec

class Ex01Test extends PropSuite:
  import Ex01.nonNegativeInt

  private val genCounter = Gen.choose(10, 100)

  // 연속해서 n 번 뽑아도 모두 0 이상이고, 같은 값이 두 번 연속 나오지 않음.
  test("Ex01.nonNegativeInt — [0, ∞) 연속 샘플 검증")(genRNG ** genCounter):
    case rng ** counter =>
      assert(checkRND(rng, counter, nonNegativeInt, _ >= 0))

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
