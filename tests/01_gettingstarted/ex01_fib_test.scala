package ko.ch01

import ko.common.*
import ko.common.Common.*

class Ex01Test extends PropSuite:
  import Ex01.fib

  test("Ex01.fib — 처음 21개 피보나치 수와 일치")(genLengthOfFibonacciSeq): i =>
    assertEquals(fib(i), theFirst21FibonacciNumbers(i))
