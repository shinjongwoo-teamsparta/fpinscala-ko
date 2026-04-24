package ko.ch13

import ko.common.{Gen, PropSuite}
import TestHelpers.genIntList

class Ex02Test extends PropSuite:

  // 길이 1 이상인 Int 리스트를 뽑고, 그 안의 피벗 인덱스도 같이 생성.
  private val genArrAndPivot: Gen[(List[Int], Int)] =
    for
      n <- Gen.choose(1, 30)
      xs <- Gen.listOfN(n, Gen.int)
      p  <- Gen.choose(0, n)
    yield (xs, p)

  test("Ex02.partition — 반환된 j 는 [l, r] 범위 안")(genArrAndPivot):
    case (xs, p) =>
      val n = xs.length
      val l = 0
      val r = n - 1
      val j: Int = ST.run([s] => () =>
        for
          arr <- STArray.fromList[s, Int](xs)
          jj  <- Ex02.partition(arr, l, r, p)
        yield jj
      )
      assert(j >= l && j <= r, s"j=$j out of [$l,$r] (xs=$xs)")

  test("Ex02.partition — j 왼쪽은 모두 < pivotVal, 오른쪽은 모두 >= pivotVal")(genArrAndPivot):
    case (xs, p) =>
      val n = xs.length
      val l = 0
      val r = n - 1
      val pivotVal = xs(p)
      val (j, after): (Int, List[Int]) = ST.run([s] => () =>
        for
          arr <- STArray.fromList[s, Int](xs)
          jj  <- Ex02.partition(arr, l, r, p)
          out <- arr.freeze
        yield (jj, out)
      )
      // 제자리 피벗: after(j) == pivotVal
      assertEquals(after(j), pivotVal, s"pivot not at j. after=$after, j=$j, xs=$xs")
      for i <- l until j do
        assert(after(i) < pivotVal, s"after($i)=${after(i)} not < $pivotVal (after=$after)")
      for i <- (j + 1) to r do
        assert(after(i) >= pivotVal, s"after($i)=${after(i)} not >= $pivotVal (after=$after)")

  test("Ex02.partition — 배열 원소 multiset 은 보존된다")(genArrAndPivot):
    case (xs, p) =>
      val n = xs.length
      val after: List[Int] = ST.run([s] => () =>
        for
          arr <- STArray.fromList[s, Int](xs)
          _   <- Ex02.partition(arr, 0, n - 1, p)
          out <- arr.freeze
        yield out
      )
      assertEquals(after.sorted, xs.sorted)
