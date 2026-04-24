package ko.ch09

import ko.common.{Gen, PropSuite}

class Ex15Test extends PropSuite:
  import Ex15.bag

  test("Ex15.bag — 빈 입력")(Gen.unit(())): _ =>
    assertEquals(bag(IndexedSeq.empty[String]), Map.empty[String, Int])

  test("Ex15.bag — 단일 원소")(Gen.unit(())): _ =>
    assertEquals(bag(IndexedSeq("rose")), Map("rose" -> 1))

  test("Ex15.bag — 같은 원소 반복")(Gen.unit(())): _ =>
    assertEquals(bag(IndexedSeq("rose", "rose", "rose")), Map("rose" -> 3))

  test("Ex15.bag — 서로 다른 원소들")(Gen.unit(())): _ =>
    assertEquals(
      bag(IndexedSeq("a", "rose", "is")),
      Map("a" -> 1, "rose" -> 1, "is" -> 1)
    )

  test("Ex15.bag — 혼합")(Gen.unit(())): _ =>
    assertEquals(
      bag(IndexedSeq("a", "rose", "is", "a", "rose")),
      Map("a" -> 2, "rose" -> 2, "is" -> 1)
    )
