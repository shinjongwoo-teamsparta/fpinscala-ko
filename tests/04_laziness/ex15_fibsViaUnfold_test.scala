package ko.ch04

import ko.common.*
import ko.common.Common.theFirst21FibonacciNumbers
import TestHelpers.*

class Ex15Test extends PropSuite:
  test("Ex15.fibsViaUnfold — 선행 항들이 피보나치 수열과 일치")(Common.genLengthOfFibonacciSeq): n =>
    assertEquals(LazyList.fibsViaUnfold.take(n).toList, theFirst21FibonacciNumbers.take(n).toList)
