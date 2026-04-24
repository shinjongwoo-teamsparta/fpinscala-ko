package ko.ch09

import ko.common.Gen
import ko.common.Common as C

// 09장 테스트 공용 헬퍼 — monoid 법칙 검증과 WC / Tree 등 챕터 내부
// ADT 에 대한 Gen 을 모아둔다.
object TestHelpers:

  // ── monoid 법칙 헬퍼 ───────────────────────────────────────────
  // 세 값 (a, b, c) 와 monoid m 이 주어지면 결합·항등 법칙을 검사.
  def assertMonoid[A](m: Monoid[A], a: A, b: A, c: A)(using
      loc: munit.Location
  ): Unit =
    assert(
      m.combine(a, m.combine(b, c)) == m.combine(m.combine(a, b), c),
      s"associativity violated: a=$a b=$b c=$c"
    )
    assert(m.combine(a, m.empty) == a, s"right identity violated: a=$a")
    assert(m.combine(m.empty, a) == a, s"left identity violated: a=$a")

  // ── Gen : 작은 정수 ────────────────────────────────────────────
  val genSmallInt: Gen[Int] = Gen.choose(-10, 10)

  // ── Gen : WC (Stub / Part) ─────────────────────────────────────
  val genWC: Gen[WC] =
    val genStub = C.genString.map(chars => WC.Stub(chars))
    val genPart = for
      lStub <- C.genStringList
      words <- C.genShortNumber
      rStub <- C.genString
    yield WC.Part(lStub.mkString(" "), words, rStub.mkString(" "))
    Gen.union(genStub, genPart)

  // ── Gen : Tree[Int] ────────────────────────────────────────────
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

  // Tree -> List 참조 구현 (Foldable[Tree].toList 검증용)
  def treeToList[A](t: Tree[A]): List[A] = t match
    case Tree.Leaf(v)      => List(v)
    case Tree.Branch(l, r) => treeToList(l) ++ treeToList(r)

  // 공용 executor — Par 기반 테스트에서만 쓴다.
  lazy val es: java.util.concurrent.ExecutorService = C.service
