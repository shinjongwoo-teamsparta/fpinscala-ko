package ko.ch05

import ko.common.{Gen, PropSuite}
import ko.common.Common.genStringList
import TestHelpers.*

class Ex09Test extends PropSuite:
  import Ex09.{map, map2} // extension methods
  // NB: map/map2/flatMap 은 Ex09 안에서 State 에 붙인 extension 이므로
  // import 하면 자동으로 .map / .map2 / .flatMap 으로 쓸 수 있다.

  // a — 리스트의 head (없으면 None), 다음 상태 — tail
  private val stateA: State[List[String], Option[String]] =
    State:
      case Nil          => (None, Nil)
      case head :: tail => (Some(head), tail)

  // b — 꼬리 길이 + 1, 다음 상태 — tail
  private val stateB: State[List[String], Int] =
    State:
      case Nil          => (0, Nil)
      case head :: tail => (tail.length + 1, tail)

  test("Ex09.State.map — head 길이로 변환, 상태는 tail 로")(genStringList): list =>
    val (b, s) = stateA.map(length).run(list)
    val expectedB = length(list.headOption)
    assertEquals(b, expectedB)
    assertEquals(s, list.drop(1))

  test("Ex09.State.map2 — 두 액션을 이어 붙이면 상태는 두 칸 앞으로")(genStringList): list =>
    val (c, s) = stateA.map2(stateB)(printResult).run(list)
    val expectedC = printResult(list.headOption, list.drop(1).length)
    assertEquals(c, expectedC)
    assertEquals(s, list.drop(2))

  private def length(maybeHead: Option[String]): Int =
    maybeHead.getOrElse("").length

  private def printResult(maybeHead: Option[String], length: Int): String =
    s"The head element is '$maybeHead', the length is $length"
