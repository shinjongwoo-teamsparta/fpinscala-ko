package ko.ch03

import ko.common.*
import ko.common.Common as C

// 테스트 공통 Gen / 변환기.
// * scala 표준 Option ↔ ko.ch03.Option alias 와 변환기
// * Option / Either 생성용 Gen
object TestHelpers:

  // scala 표준 Option / Either 는 SOption / SEither 로 별칭해
  // ko.ch03.Option / ko.ch03.Either 와 공존시킨다.
  type SOption[+A] = scala.Option[A]
  val SOption: scala.Option.type = scala.Option
  val SNone: scala.None.type = scala.None
  val SSome: scala.Some.type = scala.Some

  // ── Option 변환 ────────────────────────────────────────────────
  def sOptionToOption[A](s: SOption[A]): Option[A] = s match
    case SNone        => Option.None
    case SSome(value) => Option.Some(value)

  def optionToSOption[A](o: Option[A]): SOption[A] = o match
    case Option.None    => SNone
    case Option.Some(a) => SSome(a)

  // ── Option Gen ─────────────────────────────────────────────────
  // common.genIntOption 은 scala.Option[Int] 기준이라 ko.ch03.Option 으로 변환.
  val genIntOption: Gen[Option[Int]] =
    Gen.union(Gen.unit(Option.None), Gen.int.map(Option.Some(_)))

  val genNoneSeq: Gen[List[Option[Int]]] =
    Gen.unit(List(Option.None))

  val genListWithNone: Gen[List[Option[Int]]] =
    C.genList(genIntOption)

  val genListWithoutNone: Gen[List[Option[Int]]] =
    C.genList(Gen.int.map(Option.Some(_)))

  val genOptionSeq: Gen[List[Option[Int]]] =
    Gen.union(genNoneSeq, Gen.union(genListWithNone, genListWithoutNone))

  val genListWithRandomString: Gen[List[String]] =
    C.genList(Gen.union(Gen.unit("one"), Gen.int.map(_.toString)))

  val genListWithValidNumbers: Gen[List[String]] =
    C.genList(Gen.int.map(_.toString))

  val genStringList: Gen[List[String]] =
    Gen.union(genListWithRandomString, genListWithValidNumbers)

  // ── Either Gen ─────────────────────────────────────────────────
  val genEither: Gen[Either[String, Int]] =
    Gen.union(C.genString.map(Either.Left(_)), Gen.int.map(Either.Right(_)))
