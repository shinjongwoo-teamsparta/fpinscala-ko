package ko.ch13

import ko.common.{Gen, PropSuite}
import TestHelpers.{genIntList, genMediumIntList}

class Ex03Test extends PropSuite:

  test("Ex03.quicksort — 빈 리스트는 빈 리스트")(Gen.unit(())): _ =>
    assertEquals(Ex03.quicksort(Nil), Nil)

  test("Ex03.quicksort — 원소 하나는 그대로")(Gen.int): x =>
    assertEquals(Ex03.quicksort(scala.collection.immutable.List(x)),
                 scala.collection.immutable.List(x))

  test("Ex03.quicksort — 표준 sorted 와 일치 (짧은 리스트)")(genIntList): xs =>
    assertEquals(Ex03.quicksort(xs), xs.sorted)

  test("Ex03.quicksort — 표준 sorted 와 일치 (중간 길이)")(genMediumIntList): xs =>
    assertEquals(Ex03.quicksort(xs), xs.sorted)

  test("Ex03.qs — [0, size-1] 구간을 정렬한다 (임의 시작 구간은 건드리지 않음)")(genIntList): xs =>
    if xs.nonEmpty then
      val sorted: List[Int] = ST.run([s] => () =>
        for
          arr <- STArray.fromList[s, Int](xs)
          sz  <- arr.size
          _   <- Ex03.qs(arr, 0, sz - 1)
          out <- arr.freeze
        yield out
      )
      assertEquals(sorted, xs.sorted)
