package ko.ch04

import ko.common.*
import ko.common.Common.theFirst21FibonacciNumbers
import TestHelpers.*

class Ex13Test extends PropSuite:
  // 무한 LazyList. 선행 21 항 범위 안에서 take(n) 만 비교.
  test("Ex13.fibs — 선행 항들이 피보나치 수열과 일치")(Common.genLengthOfFibonacciSeq): n =>
    assertEquals(LazyList.fibs.take(n).toList, theFirst21FibonacciNumbers.take(n).toList)
