package ko.ch09

import ko.common.{Gen, PropSuite}

class Ex14Test extends PropSuite:
  import Ex01.intAddition
  given Monoid[Int] = intAddition
  import Ex14.mapMergeMonoid

  test("Ex14.mapMergeMonoid — 중첩 Map 합치기")(Gen.unit(())): _ =>
    val M = mapMergeMonoid[String, Map[String, Int]]
    val m1 = Map("o1" -> Map("i1" -> 1, "i2" -> 2))
    val m2 = Map("o1" -> Map("i2" -> 3))
    val m3 = M.combine(m1, m2)
    assertEquals(m3, Map("o1" -> Map("i1" -> 1, "i2" -> 5)))

  test("Ex14.mapMergeMonoid — empty 와 결합")(Gen.unit(())): _ =>
    val M = mapMergeMonoid[String, Int]
    assertEquals(M.combine(M.empty, Map("a" -> 1)), Map("a" -> 1))
    assertEquals(M.combine(Map("a" -> 1), M.empty), Map("a" -> 1))

  test("Ex14.mapMergeMonoid — 서로 다른 키는 union")(Gen.unit(())): _ =>
    val M = mapMergeMonoid[String, Int]
    assertEquals(
      M.combine(Map("a" -> 1), Map("b" -> 2)),
      Map("a" -> 1, "b" -> 2)
    )
