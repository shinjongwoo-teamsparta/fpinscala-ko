package ko.ch08

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex01Test extends PropSuite:

  // Reference 를 구체 구현체로 고정해 테스트. 학습자가 짠 Ex01.map2/many1
  // 는 Parsers[Parser] 위에서 정의되므로, Reference 를 넘겨 주면 실제
  // 구동 가능한 Parser 를 얻는다.
  private val P = Reference
  import P.*

  test("Ex01.map2 — 'a' ** 'b' 는 'ab' 만 받는다")(Gen.unit(())): _ =>
    val p = Ex01.map2(P)(char('a'), char('b'))((a, b) => s"$a$b")
    assertEquals(p.run("ab"), Right("ab"))
    assert(p.run("ba").isLeft)
    assert(p.run("aa").isLeft)
    assert(p.run("a").isLeft)
    assert(p.run("b").isLeft)
    assert(p.run("c").isLeft)

  test("Ex01.map2 — 두 파서 결과에 f 적용")(genChar ** genChar): (a, b) =>
    if a != b then
      val p = Ex01.map2(P)(char(a), char(b))((x, y) => s"$x-$y")
      assertEquals(p.run(s"$a$b"), Right(s"$a-$b"))

  test("Ex01.many1 — 'a' 가 최소 1번 이상")(Gen.unit(())): _ =>
    val numA = Ex01.many1(P)(char('a')).map(_.size)
    assertEquals(numA.run("aaa"), Right(3))
    assertEquals(numA.run("a"), Right(1))
    assert(numA.run("b").isLeft)
    assert(numA.run("").isLeft)

  test("Ex01.many1 — 'a'* 뒤 'b'+ 조합")(Gen.unit(())): _ =>
    val aStar = char('a').many.slice.map(_.length)
    val bPlus = Ex01.many1(P)(char('b')).slice.map(_.length)
    val combined = aStar ** bPlus
    assertEquals(combined.run("bbb"), Right((0, 3)))
    assertEquals(combined.run("abbb"), Right((1, 3)))
    assertEquals(combined.run("aaabbb"), Right((3, 3)))
    assertEquals(combined.run("b"), Right((0, 1)))
    assert(combined.run("").isLeft)
    assert(combined.run("a").isLeft)
    assert(combined.run("aaa").isLeft)
