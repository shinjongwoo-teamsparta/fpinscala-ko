package ko.ch05

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

import scala.annotation.tailrec

class Ex08Test extends PropSuite:
  import Ex08.{mapViaFlatMap, map2ViaFlatMap}
  import Ex02.double
  import RNG.int

  private val genCounter = Gen.choose(10, 100)
  private val isInInterval: Double => Boolean = d => 0 <= d && d < 1

  test("Ex08.mapViaFlatMap — Rand[Int].map(_.toString) 가 숫자 문자열을 냄")(genRNG ** genCounter):
    case rng ** counter =>
      assert(checkRND(rng, counter, mapViaFlatMap(int)(_.toString), _.toIntOption.isDefined))

  test("Ex08.map2ViaFlatMap — double 둘을 합쳐도 각각 [0,1) 이고 서로 다름")(genRNG ** genCounter):
    case rng ** counter =>
      val randC = map2ViaFlatMap(double, double)((d1, d2) => (d1, d2))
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
