package ko.ch09

import ko.common.PropSuite
import ko.common.Gen.`**`
import TestHelpers.{assertMonoid, genWC}

class Ex10Test extends PropSuite:
  import Ex10.wcMonoid

  test("Ex10.wcMonoid — monoid 법칙")(genWC ** genWC ** genWC):
    case a ** b ** c => assertMonoid(wcMonoid, a, b, c)

  test("Ex10.wcMonoid — empty 는 Stub(\"\")")(ko.common.Gen.unit(())): _ =>
    assertEquals(wcMonoid.empty, WC.Stub(""))
