package ko.ch09

import ko.common.PropSuite
import ko.common.Common.{genStringList, genStringIndexedSeq, genStringLazyList}
import Monoid.stringMonoid

class Ex17Test extends PropSuite:
  import Ex01.intAddition

  given Monoid[Int] = intAddition
  given Monoid[String] = stringMonoid

  // Foldable[List], Foldable[IndexedSeq], Foldable[LazyList] given 인스턴스가
  // ex17 파일의 top-level 에 있어, 같은 package 안에서는 import 없이도 보이지만
  // 명시적으로 summon 하여 인스턴스의 존재를 확인한다.
  summon[Foldable[List]]
  summon[Foldable[IndexedSeq]]
  summon[Foldable[LazyList]]

  test("Ex17.Foldable[List]")(genStringList): list =>
    val expected = list.map(_.length).sum
    assertEquals(list.foldRight(0)((s, acc) => s.length + acc), expected)
    assertEquals(list.foldLeft(0)((acc, s) => s.length + acc), expected)
    assertEquals(list.foldMap[Int](_.length), expected)
    assertEquals(list.combineAll, list.mkString)
    assertEquals(list.toList, list)

  test("Ex17.Foldable[IndexedSeq]")(genStringIndexedSeq): seq =>
    val expected = seq.map(_.length).sum
    assertEquals(seq.foldRight(0)((s, acc) => s.length + acc), expected)
    assertEquals(seq.foldLeft(0)((acc, s) => s.length + acc), expected)
    assertEquals(seq.foldMap[Int](_.length), expected)
    assertEquals(seq.combineAll, seq.mkString)
    assertEquals(seq.toList, List.from(seq))

  test("Ex17.Foldable[LazyList]")(genStringLazyList): ll =>
    val expected = ll.map(_.length).sum
    assertEquals(ll.foldRight(0)((s, acc) => s.length + acc), expected)
    assertEquals(ll.foldLeft(0)((acc, s) => s.length + acc), expected)
    assertEquals(ll.foldMap[Int](_.length), expected)
    assertEquals(ll.combineAll, ll.mkString)
    assertEquals(ll.toList, List.from(ll))
