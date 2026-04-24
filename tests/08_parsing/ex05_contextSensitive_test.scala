package ko.ch08

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex05Test extends PropSuite:

  private val P = Reference
  import P.*

  private val nonNegativeInt = Ex05.nonNegativeInt(P)
  private val nConsecutiveAs = Ex05.nConsecutiveAs(P)

  private val genNonNegExamples: Gen[(Int, Char, String)] =
    for
      posInt <- Gen.int.map(_.abs)
      c <- genChar
      str <- genString
    yield (posInt, c, str)

  test("Ex05.nonNegativeInt — 비음수 정수 인식")(genNonNegExamples):
    case (posInt, c, str) =>
      assertEquals(nonNegativeInt.run(posInt.toString), Right(posInt))
      assert(nonNegativeInt.run(s"-$posInt").isLeft)
      // 소문자 a-z 는 숫자가 아니므로 실패해야 함.
      assert(nonNegativeInt.run(c.toString).isLeft)
      // 소문자 문자열도 실패.
      if str.nonEmpty then assert(nonNegativeInt.run(str).isLeft)

  test("Ex05.nConsecutiveAs — 앞 숫자만큼 'a' 가 따라오면 성공")(Gen.unit(())): _ =>
    assertEquals(nConsecutiveAs.run("0"), Right(0))
    assertEquals(nConsecutiveAs.run("1a"), Right(1))
    assertEquals(nConsecutiveAs.run("2aa"), Right(2))
    assertEquals(nConsecutiveAs.run("4aaaa"), Right(4))
    assertEquals(nConsecutiveAs.run("0aaaa"), Right(0))
    // 뒤에 여분은 검증 범위 밖이므로 2 로 성공.
    assertEquals(nConsecutiveAs.run("2aaaa"), Right(2))

  test("Ex05.nConsecutiveAs — 숫자 부족/없음/음수 는 실패")(Gen.unit(())): _ =>
    assert(nConsecutiveAs.run("4bcde").isLeft)
    assert(nConsecutiveAs.run("4baaa").isLeft)
    assert(nConsecutiveAs.run("aaaa").isLeft)
    assert(nConsecutiveAs.run("-4aaaa").isLeft)
