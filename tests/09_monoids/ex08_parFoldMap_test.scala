package ko.ch09

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import ko.common.Common.{genString, genBooleanIndexedSeq}
import Monoid.stringMonoid
import TestHelpers.es

class Ex08Test extends PropSuite:
  import Ex01.intAddition
  import Ex08.{par, parFoldMap}

  private def trueCounter(b: Boolean): Int = if b then 1 else 0
  private def trueCounter(seq: Seq[Boolean]): Int = seq.count(identity)

  test("Ex08.par — Par[String] 위의 monoid 법칙")(
    genString ** genString ** genString
  ):
    case s1 ** s2 ** s3 =>
      val a = Par.unit(s1)
      val b = Par.unit(s2)
      val c = Par.unit(s3)
      val m = par(stringMonoid)

      assertEquals(
        m.combine(a, m.combine(b, c)).run(es),
        m.combine(m.combine(a, b), c).run(es),
        "associativity"
      )
      assertEquals(m.combine(a, m.empty).run(es), a.run(es), "right identity")
      assertEquals(m.combine(m.empty, a).run(es), a.run(es), "left identity")

  test("Ex08.parFoldMap — Boolean IndexedSeq 합산")(genBooleanIndexedSeq): seq =>
    assertEquals(
      parFoldMap(seq, intAddition)(trueCounter).run(es),
      trueCounter(seq)
    )
