package ko.ch03

import ko.common.*
import ko.common.Gen.`**`
import TestHelpers.*

class Ex03Test extends PropSuite:

  test("Ex03.map2")(genIntOption ** genIntOption):
    case (Option.Some(a), Option.Some(b)) =>
      assertEquals(Ex03.map2(Option.Some(a), Option.Some(b))(_ + _), Option.Some(a + b))
    case (opt1, opt2) =>
      assertEquals(Ex03.map2(opt1, opt2)(_ + _), Option.None)
