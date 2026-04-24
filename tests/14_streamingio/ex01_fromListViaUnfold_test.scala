package ko.ch14

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex01Test extends PropSuite:
  import Ex01.{fromListViaUnfold, fromLazyListViaUnfold}

  test("Ex01.fromListViaUnfold — toList 는 원래 리스트 그대로")(genIntList): xs =>
    assertEquals(fromListViaUnfold(xs).toList, xs)

  test("Ex01.fromListViaUnfold — 빈 리스트는 출력 없음")(Gen.unit(())): _ =>
    assertEquals(fromListViaUnfold(List.empty[Int]).toList, List.empty[Int])

  test("Ex01.fromLazyListViaUnfold — toList 는 원래 LazyList 와 동치")(genIntList): xs =>
    assertEquals(fromLazyListViaUnfold(LazyList.from(xs)).toList, xs)
