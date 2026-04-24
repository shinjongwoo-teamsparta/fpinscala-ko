package ko.ch04

import ko.common.*
import TestHelpers.*

class Ex14Test extends PropSuite:
  // 상태 m 이 n 을 넘으면 종료. 1..n 의 유한 LazyList 가 나온다.
  test("Ex14.unfold — 1 부터 n 까지 생성")(genMidInt): n =>
    val genFirstNumbers: Int => Option[(Int, Int)] =
      m => if m > n then None else Some((m, m + 1))
    assertEquals(LazyList.unfold(1)(genFirstNumbers).toList, (1 to n).toList)
