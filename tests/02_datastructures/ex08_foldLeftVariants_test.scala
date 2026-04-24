package ko.ch02

import ko.common.*
import TestHelpers.*

class Ex08Test extends PropSuite:
  import Ex08.*

  test("Ex08.sumViaFoldLeft")(genIntList): l =>
    assertEquals(sumViaFoldLeft(l), listToSList(l).sum)

  test("Ex08.productViaFoldLeft")(genDoubleList): l =>
    assertEquals(productViaFoldLeft(l), listToSList(l).product)

  test("Ex08.lengthViaFoldLeft")(genIntList): l =>
    assertEquals(lengthViaFoldLeft(l), listToSList(l).length)
