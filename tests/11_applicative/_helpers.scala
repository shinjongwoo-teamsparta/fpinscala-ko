package ko.ch11

import ko.common.Gen
import ko.common.Common

// ══════════════════════════════════════════════════════════════════
// 11장 테스트 헬퍼
//
// · 구체 Applicative/Monad 인스턴스: optionMonad / eitherRightMonad /
//   listApplicative 등을 테스트에서 쉽게 가져다 쓰도록 re-export.
// · Validated 검증용 작은 Gen 들.
// · Tree 생성용 Gen.
// ══════════════════════════════════════════════════════════════════

object TestHelpers:
  // ── 자주 쓰는 Gen ──────────────────────────────────────────────
  val genInt: Gen[Int] = Gen.int
  val genSmallInt: Gen[Int] = Gen.choose(-20, 20)
  val genIntList: Gen[List[Int]] = Common.genIntList
  val genStringList: Gen[List[String]] = Common.genStringList
  val genShort: Gen[Int] = Common.genShortNumber

  // Option 생성기 — 절반 정도가 None
  def genOption[A](g: Gen[A]): Gen[Option[A]] =
    Gen.boolean.flatMap:
      case true  => g.map(Some(_))
      case false => Gen.unit(None)

  val genIntOption: Gen[Option[Int]] = genOption(genInt)

  // Either[String, Int] 생성기
  val genEitherStringInt: Gen[Either[String, Int]] =
    Gen.boolean.flatMap:
      case true  => genInt.map(Right(_))
      case false => Common.genString.map(Left(_))

  // Tree 생성기 — 분기 폭은 작게.
  def genTree[A](g: Gen[A]): Gen[Tree[A]] =
    def loop(depth: Int): Gen[Tree[A]] =
      for
        h <- g
        n <- Gen.choose(0, if depth <= 0 then 1 else 3)
        kids <- Gen.listOfN(n, loop(depth - 1))
      yield Tree(h, kids)
    loop(3)

  val genIntTree: Gen[Tree[Int]] = genTree(genSmallInt)

  // Map[String, Int] 생성기
  val genStringIntMap: Gen[Map[String, Int]] =
    for
      n <- Gen.choose(0, 6)
      ks <- Gen.listOfN(n, Common.genString)
      vs <- Gen.listOfN(n, genSmallInt)
    yield ks.zip(vs).toMap
