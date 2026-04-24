package ko.ch13

import ko.common.{Gen, PropSuite}
import ko.common.Common as C
import TestHelpers.genIntList

class Ex01Test extends PropSuite:

  // fill 이 쓰는 key/value 쌍을 Gen 으로 만든다. 배열 크기 n 을 뽑고
  // 그 안에서 인덱스와 값을 섞는다.
  private val genSizeAndMap: Gen[(Int, Map[Int, Int])] =
    for
      n <- Gen.choose(1, 20)
      kvs <- Gen.listOfN(
               n,
               for
                 k <- Gen.choose(0, n)
                 v <- Gen.int
               yield (k, v)
             )
    yield (n, kvs.toMap)

  test("Ex01.fill — map 의 모든 (k, v) 가 배열의 해당 위치에 반영된다")(genSizeAndMap):
    case (n, m) =>
      // 초깃값 0 으로 채워진 배열에 fill 을 적용 후 freeze.
      val result: List[Int] = ST.run([s] => () =>
        for
          arr <- STArray[s, Int](n, 0)
          _   <- Ex01.fill(arr, m)
          out <- arr.freeze
        yield out
      )
      assertEquals(result.length, n)
      // 각 인덱스 i 가 map 에 있으면 m(i), 없으면 초깃값 0.
      for i <- 0 until n do
        val expected = m.getOrElse(i, 0)
        assertEquals(result(i), expected, s"at index $i")

  test("Ex01.fill — 빈 map 은 배열을 바꾸지 않는다")(Gen.choose(0, 20)): n =>
    val result: List[Int] = ST.run([s] => () =>
      for
        arr <- STArray[s, Int](n, 42)
        _   <- Ex01.fill(arr, Map.empty[Int, Int])
        out <- arr.freeze
      yield out
    )
    assertEquals(result, scala.collection.immutable.List.fill(n)(42))
