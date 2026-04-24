package ko.ch05

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

import scala.annotation.tailrec

class Ex07Test extends PropSuite:
  import Ex07.flatMap
  import Ex01.nonNegativeInt
  import RNG.{Rand, unit}

  private val genCounter = Gen.choose(10, 100)
  private val genSmallPosNum = Gen.choose(1, 1000)

  // flatMap 위에 nonNegativeLessThan 을 올려 0 <= i < n 을 보장하는지.
  test("Ex07.flatMap — nonNegativeLessThan(n) 이 [0, n) 을 지킴")(genRNG ** genCounter ** genSmallPosNum):
    case rng ** counter ** limit =>
      def nonNegativeLessThan(n: Int): Rand[Int] =
        flatMap(nonNegativeInt): i =>
          val mod = i % n
          if i + (n - 1) - mod >= 0 then unit(mod) else nonNegativeLessThan(n)
      assert(checkRNGNonNegativeLessThan(rng, counter, nonNegativeLessThan(limit), limit))

  private def checkRNGNonNegativeLessThan(rng: RNG, counter: Int, generate: Rand[Int], limit: Int): Boolean =
    @tailrec
    def loop(rng: RNG, counter: Int): Boolean =
      counter < 0 || {
        val (i, rng2) = generate(rng)
        if 0 <= i && i < limit then loop(rng2, counter - 1)
        else fail(s"The generated value '$i' isn't in the interval [0, $limit).")
      }
    loop(rng, counter)
