package ko.ch03

import ko.common.*
import ko.common.Common as C
import ko.common.Gen.`**`
import TestHelpers.*

class Ex06Test extends PropSuite:

  // ex06 에서 정의하는 extension 을 사용.
  // (Name / Age / Person 은 map2 테스트에서 함께 쓴다.)
  case class Name(value: String)
  object Name:
    def make(name: String): Either[String, Name] =
      if name == "" || name == null then Either.Left("Name is empty.")
      else Either.Right(Name(name))

  case class Age(value: Int)
  object Age:
    def make(age: Int): Either[String, Age] =
      if age < 0 then Either.Left("Age is out of range.")
      else Either.Right(Age(age))

  case class Person(name: Name, age: Age)

  private val genName: Gen[String] =
    Gen.union(Gen.unit(""), C.genString)

  private val genAge: Gen[Int] =
    Gen.choose(-50, 50)

  test("Ex06.map")(genEither): either =>
    val expected = either match
      case Either.Left(_)  => either
      case Either.Right(n) => Either.Right(n / 2)
    assertEquals(either.map(_ / 2), expected)

  test("Ex06.flatMap")(genEither): either =>
    val f: Int => Either[String, Int] =
      n => if n % 2 == 0 then Either.Right(n / 2) else Either.Left("An odd number")
    val expected = either match
      case Either.Left(_)                => either
      case Either.Right(n) if n % 2 != 0 => Either.Left("An odd number")
      case Either.Right(n)               => Either.Right(n / 2)
    assertEquals(either.flatMap(f), expected)

  test("Ex06.orElse")(genEither ** genEither):
    case (Either.Left(_), either2)  =>
      assertEquals((Either.Left("x"): Either[String, Int]).orElse(either2), either2)
    case (Either.Right(r1), either2) =>
      assertEquals(Either.Right(r1).orElse(either2), Either.Right(r1))

  test("Ex06.map2")(genName ** genAge):
    case name ** age =>
      val expected = (name, age) match
        case ("", _)         => Either.Left("Name is empty.")
        case (_, n) if n < 0 => Either.Left("Age is out of range.")
        case _               => Either.Right(Person(Name(name), Age(age)))
      assertEquals(Name.make(name).map2(Age.make(age))(Person(_, _)), expected)
