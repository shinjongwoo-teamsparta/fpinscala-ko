package ko.ch14

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex04Test extends PropSuite:
  import Ex04.tally

  test("Ex04.tally [intAddition] — Output 열이 scanLeft(0)(_ + _)")(genIntList): xs =>
    given Monoid[Int] = Monoid.intAddition
    val out = tally(Pull.fromList(xs)).toList
    assertEquals(out, xs.scanLeft(0)(_ + _))

  test("Ex04.tally [stringConcat] — Output 열이 scanLeft(\"\")(_ + _)")(genIntList): xs =>
    given Monoid[String] = Monoid.stringConcat
    val ss = xs.map(_.toString)
    val out = tally(Pull.fromList(ss)).toList
    assertEquals(out, ss.scanLeft("")(_ + _))

  test("Ex04.tally — 빈 입력이어도 empty 한 번은 내보낸다")(Gen.unit(())): _ =>
    given Monoid[Int] = Monoid.intAddition
    assertEquals(tally(Pull.fromList(List.empty[Int])).toList, List(0))
