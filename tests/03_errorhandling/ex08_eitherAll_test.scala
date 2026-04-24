package ko.ch03

import ko.common.*
import ko.common.Common as C
import ko.common.Gen.`**`
import TestHelpers.*

class Ex08Test extends PropSuite:

  case class Name(value: String)
  object Name:
    def make2(name: String): Either[List[String], Name] =
      if name == "" || name == null then Either.Left(List("Name is empty."))
      else Either.Right(Name(name))

  case class Age(value: Int)
  object Age:
    def make2(age: Int): Either[List[String], Age] =
      if age < 0 then Either.Left(List("Age is out of range."))
      else Either.Right(Age(age))

  case class Person(name: Name, age: Age)

  private val genName: Gen[String] = Gen.union(Gen.unit(""), C.genString)
  private val genPosAge: Gen[Int] = Gen.choose(1, 50)
  private val genAge: Gen[Int] = Gen.choose(-50, 50)

  private val genAgesList: Gen[List[Int]] =
    Gen.union(
      Gen.choose(0, 10).flatMap(n => Gen.listOfN(n, genPosAge)),
      Gen.choose(0, 10).flatMap(n => Gen.listOfN(n, genAge))
    )

  test("Ex08.map2All")(genName ** genAge):
    case name ** age =>
      val expected: Either[List[String], Person] = (name, age) match
        case ("", n) if n < 0 => Either.Left(List("Name is empty.", "Age is out of range."))
        case ("", _)          => Either.Left(List("Name is empty."))
        case (_, n) if n < 0  => Either.Left(List("Age is out of range."))
        case _                => Either.Right(Person(Name(name), Age(age)))
      assertEquals(Ex08.map2All(Name.make2(name), Age.make2(age), Person(_, _)), expected)

  test("Ex08.traverseAll")(genAgesList): ageList =>
    val negCount = ageList.count(_ < 0)
    val expected: Either[List[String], List[Age]] =
      if negCount > 0 then Either.Left(List.fill(negCount)("Age is out of range."))
      else Either.Right(ageList.map(Age(_)))
    assertEquals(Ex08.traverseAll(ageList, Age.make2), expected)

  test("Ex08.sequenceAll")(genAgesList): ageList =>
    val negCount = ageList.count(_ < 0)
    val expected: Either[List[String], List[Age]] =
      if negCount > 0 then Either.Left(List.fill(negCount)("Age is out of range."))
      else Either.Right(ageList.map(Age(_)))
    assertEquals(Ex08.sequenceAll(ageList.map(Age.make2)), expected)
