package ko.ch09

import ko.common.PropSuite
import ko.common.Gen.`**`
import ko.common.Common.{genIntList, genStringList, genBooleanList}
import Monoid.stringMonoid

class Ex04Test extends PropSuite:
  import Ex01.{intAddition, intMultiplication, booleanOr, booleanAnd}
  import Ex04.combineAll

  test("Ex04.combineAll")(genIntList ** genStringList ** genBooleanList):
    case ilist ** slist ** blist =>
      assertEquals(combineAll(slist, stringMonoid), slist.mkString)
      assertEquals(combineAll(ilist, intAddition), ilist.sum)
      assertEquals(combineAll(ilist, intMultiplication), ilist.product)
      assertEquals(combineAll(blist, booleanOr), blist.exists(identity))
      assertEquals(combineAll(blist, booleanAnd), blist.forall(identity))
