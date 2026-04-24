package ko.ch14

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex07Test extends PropSuite:
  import Ex07.{exists, existsHalting}

  // exists: 입력 xs 를 f 로 본 boolean 들의 "OR scan" — 즉,
  // false 로 시작해서 한 번이라도 true 가 관찰되면 그 이후는 모두 true.
  // 책의 구현은 Monoid.booleanOr 기반 tally 라 맨 앞에 empty = false 가
  // 한 번 더 들어간다.
  test("Ex07.exists — booleanOr scan 과 동치 (항상 false predicate)")(genIntList): xs =>
    val out = exists[Int](_ => false)(Stream(xs*)).toList
    val expected = xs.map(_ => false).scanLeft(false)(_ || _)
    assertEquals(out, expected)

  test("Ex07.exists — 참인 원소가 있으면 그 뒤로 전부 true (scan)")(genIntList): xs =>
    val out = exists[Int](_ > 0)(Stream(xs*)).toList
    val expected = xs.map(_ > 0).scanLeft(false)(_ || _)
    assertEquals(out, expected)

  test("Ex07.exists — 짝수 predicate")(genIntList): xs =>
    val out = exists[Int](_ % 2 == 0)(Stream(xs*)).toList
    val expected = xs.map(_ % 2 == 0).scanLeft(false)(_ || _)
    assertEquals(out, expected)

  // existsHalting: "처음 true 가 한 번 관찰된 순간, true 만 남기고 끝난다."
  // - 전혀 true 가 나오지 않으면 출력 없음 (빈 리스트).
  // - 처음 true 가 등장하면, 그 true 하나만 내보내고 종료.
  //
  // (즉, exists 의 scanLeft 결과를 "첫 true 앞까지의 false 들은 전부 버리고,
  // 그 첫 true 하나만" 남긴 형태.)
  private def existsHaltingSpec(xs: List[Int], f: Int => Boolean): List[Boolean] =
    if xs.exists(f) then List(true) else List.empty

  test("Ex07.existsHalting — true 가 한 번도 없으면 출력 없음")(genIntList): xs =>
    val out = existsHalting[Int](_ => false)(Stream(xs*)).toList
    assertEquals(out, existsHaltingSpec(xs, _ => false))

  test("Ex07.existsHalting — 처음 true 하나만 남긴다 (양수 predicate)")(genIntList): xs =>
    val f: Int => Boolean = _ > 0
    val out = existsHalting[Int](f)(Stream(xs*)).toList
    assertEquals(out, existsHaltingSpec(xs, f))

  test("Ex07.existsHalting — 짝수 predicate")(genIntList): xs =>
    val f: Int => Boolean = _ % 2 == 0
    val out = existsHalting[Int](f)(Stream(xs*)).toList
    assertEquals(out, existsHaltingSpec(xs, f))
