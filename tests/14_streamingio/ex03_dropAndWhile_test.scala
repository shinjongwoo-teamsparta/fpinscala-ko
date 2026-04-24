package ko.ch14

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex03Test extends PropSuite:
  import Ex03.{drop, takeWhile, dropWhile}

  test("Ex03.drop — 표준 List.drop 과 동치")(genIntList ** genNonNegative):
    case xs ** n =>
      assertEquals(drop(Pull.fromList(xs), n).toList, xs.drop(n))

  test("Ex03.drop — 음수·0 은 원본 그대로")(genIntList): xs =>
    assertEquals(drop(Pull.fromList(xs), 0).toList, xs)
    assertEquals(drop(Pull.fromList(xs), -5).toList, xs)

  // takeWhile: 내보낸 원소열은 xs.takeWhile(f), 그리고 결과(=남은 Pull) 의
  // toList 는 xs.dropWhile(f) 와 동치여야 한다.
  for (label, f) <- predicates do
    test(s"Ex03.takeWhile [$label] — 출력 == xs.takeWhile, 남은 Pull == xs.dropWhile")(genIntList): xs =>
      val p = takeWhile(Pull.fromList(xs))(f)
      // fold 로 (결과=남은 Pull, 누적=출력들) 을 한 번에 얻는다.
      val (remainder, emitted) =
        p.fold(List.newBuilder[Int]): (b, o) =>
          b += o
      assertEquals(emitted.result, xs.takeWhile(f))
      assertEquals(remainder.toList, xs.dropWhile(f))

  // dropWhile: 출력 없음, 결과(=남은 Pull) 의 toList 는 xs.dropWhile(f).
  for (label, f) <- predicates do
    test(s"Ex03.dropWhile [$label] — 출력 없음, 남은 Pull == xs.dropWhile")(genIntList): xs =>
      val p = dropWhile(Pull.fromList(xs))(f)
      val (remainder, emitted) =
        p.fold(List.newBuilder[Nothing]): (b, o) =>
          b
      assertEquals(emitted.result, List.empty[Nothing])
      assertEquals(remainder.toList, xs.dropWhile(f))
