package ko.ch09

import ko.common.PropSuite
import ko.common.Common.genIntOption

class Ex19Test extends PropSuite:
  import Ex01.intAddition
  given Monoid[Int] = intAddition
  summon[Foldable[Option]]

  test("Ex19.Foldable[Option]")(genIntOption): option =>
    val expected = option.getOrElse(0)
    assertEquals(option.foldRight(0)(_ + _), expected)
    assertEquals(option.foldLeft(0)(_ + _), expected)
    assertEquals(option.foldMap[Int](identity), expected)
    assertEquals(option.combineAll, expected)

  test("Ex19.Foldable[Option].toList")(genIntOption): option =>
    assertEquals(option.toList, List.from(option))
