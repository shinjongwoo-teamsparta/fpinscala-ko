package ko.ch09

import ko.common.PropSuite
import TestHelpers.{genIntTree, treeToList}

class Ex18Test extends PropSuite:
  summon[Foldable[Tree]]

  test("Ex18.Foldable[Tree] — 최대값")(genIntTree): tree =>
    // foldRight/foldLeft/foldMap/combineAll 이 (min=Int.MinValue) monoid 로
    // 가장 큰 Leaf 값을 찾아내는지 확인.
    given Monoid[Int] = new:
      def combine(a1: Int, a2: Int): Int = a1 max a2
      val empty: Int = Int.MinValue

    def maxTree(t: Tree[Int]): Int = t match
      case Tree.Leaf(v)      => v
      case Tree.Branch(l, r) => maxTree(l) max maxTree(r)

    val expected = maxTree(tree)
    assertEquals(tree.foldRight(Int.MinValue)(_ max _), expected)
    assertEquals(tree.foldLeft(Int.MinValue)(_ max _), expected)
    assertEquals(tree.foldMap[Int](identity), expected)
    assertEquals(tree.combineAll, expected)

  test("Ex18.Foldable[Tree].toList")(genIntTree): tree =>
    assertEquals(tree.toList, treeToList(tree))
