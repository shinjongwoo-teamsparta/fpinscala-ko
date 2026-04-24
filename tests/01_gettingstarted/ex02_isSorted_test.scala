package ko.ch01

import ko.common.*
import ko.common.Common.*

class Ex02Test extends PropSuite:
  import Ex02.isSorted

  private val genSortedArray: Gen[Array[Int]] =
    genList(genShortNumber).map(_.sorted.toArray)

  private val genUnsortedArray: Gen[Array[Int]] =
    for
      n <- Gen.choose(2, 20)
      list <- Gen.listOfN(n, genShortNumber)
    yield
      list.zipWithIndex.map:
        case (num, i) =>
          if i % 2 == 0 then num + 100
          else num - 100
      .toArray

  test("Ex02.isSorted — 정렬된 배열은 true")(genSortedArray): array =>
    assert(isSorted[Int](array, _ > _))

  test("Ex02.isSorted — 어긋난 배열은 false")(genUnsortedArray): array =>
    assert(!isSorted[Int](array, _ > _))
