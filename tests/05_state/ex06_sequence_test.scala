package ko.ch05

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

import scala.annotation.tailrec

class Ex06Test extends PropSuite:
  import Ex06.sequence
  import RNG.{Rand, int}

  private val genCounter = Gen.choose(10, 100)
  private val genLengthOfList = Gen.choose(-5, 20)

  test("Ex06.sequence — 길이 n 의 Rand 리스트를 Rand[List] 로 뒤집음")(genRNG ** genCounter ** genLengthOfList):
    case rng ** counter ** lengthOfList =>
      val rands: Rand[List[Int]] = sequence(List.fill(lengthOfList)(int))
      if lengthOfList <= 0 then assert(rands(rng)._1.isEmpty)
      else assert(checkRND(rng, counter, rands, list => list == list.distinct))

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
