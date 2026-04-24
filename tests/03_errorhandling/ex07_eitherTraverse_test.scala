package ko.ch03

import ko.common.*
import TestHelpers.*

class Ex07Test extends PropSuite:

  case class Age(value: Int)
  object Age:
    def make(age: Int): Either[String, Age] =
      if age < 0 then Either.Left("Age is out of range.")
      else Either.Right(Age(age))

  private val genPosAge: Gen[Int] = Gen.choose(1, 50)
  private val genAge: Gen[Int] = Gen.choose(-50, 50)

  private val genAgesList: Gen[List[Int]] =
    Gen.union(
      Gen.choose(0, 10).flatMap(n => Gen.listOfN(n, genPosAge)),
      Gen.choose(0, 10).flatMap(n => Gen.listOfN(n, genAge))
    )

  test("Ex07.traverse")(genAgesList): ageList =>
    val expected: Either[String, List[Age]] =
      if ageList.exists(_ < 0) then Either.Left("Age is out of range.")
      else Either.Right(ageList.map(Age(_)))
    assertEquals(Ex07.traverse(ageList)(Age.make), expected)

  test("Ex07.sequence")(genAgesList): ageList =>
    val expected: Either[String, List[Age]] =
      if ageList.exists(_ < 0) then Either.Left("Age is out of range.")
      else Either.Right(ageList.map(Age(_)))
    assertEquals(Ex07.sequence(ageList.map(Age.make)), expected)
