package ko.ch02

import ko.common.*
import ko.common.Common as C

// 테스트에서 공통으로 쓰는 변환기와 Gen 들.
// * scala 표준 List ↔ ko.ch02.List 변환
// * 챕터 내 ADT 를 담은 Gen
// * Tree 생성용 Gen
object TestHelpers:

  // scala 표준 List 를 SList 로 별칭해 ko.ch02.List 와 공존시킨다.
  type SList[+A] = scala.collection.immutable.List[A]
  val SList: scala.collection.immutable.List.type = scala.collection.immutable.List
  val SNil: scala.collection.immutable.Nil.type = scala.collection.immutable.Nil

  // ── List 변환 ──────────────────────────────────────────────────
  def listToSList[A](l: List[A]): SList[A] = l match
    case List.Nil         => SList.empty
    case List.Cons(x, xs) => x +: listToSList(xs)

  def sListToList[A](s: SList[A]): List[A] = s match
    case SNil       => List.Nil
    case h :: tail  => List.Cons(h, sListToList(tail))

  // ── List Gen ───────────────────────────────────────────────────
  val genIntList: Gen[List[Int]] = C.genIntList.map(sListToList)
  val genDoubleList: Gen[List[Double]] = C.genDoubleList.map(sListToList)
  val genListOfIntLists: Gen[List[List[Int]]] =
    for
      n <- C.genShortNumber
      s <- Gen.listOfN(n, genIntList)
    yield sListToList(s)

  val genSmallNum: Gen[Int] = Gen.choose(-10, 10)

  // ── Tree 변환 ──────────────────────────────────────────────────
  // 트리를 리스트로 "납작하게 펴서" 비교용으로 쓴다.
  // Leaf(v) → List(Some(v)), Branch(l, r) → None +: flatten(l) ++ flatten(r)
  def treeToSList[A](t: Tree[A]): SList[Option[A]] = t match
    case Tree.Leaf(v)      => SList(Some(v))
    case Tree.Branch(l, r) => (Option.empty[A] +: treeToSList(l)) ++ treeToSList(r)

  // ── Tree Gen ───────────────────────────────────────────────────
  def genTree[A](g: Gen[A]): Gen[Tree[A]] =
    def loop(): Gen[Tree[A]] =
      Gen.boolean.flatMap:
        if _ then g.map(Tree.Leaf(_))
        else
          for
            l <- loop()
            r <- loop()
          yield Tree.Branch(l, r)
    loop()

  val genIntTree: Gen[Tree[Int]] = genTree(Gen.int)
