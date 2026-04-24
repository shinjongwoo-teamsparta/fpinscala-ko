package ko.ch08

import ko.common.Gen
import ko.common.Common

// ══════════════════════════════════════════════════════════════════
// 08장 테스트 헬퍼
//
// 테스트는 Reference 구현 위에서 돌린다. 문자열, 문자 Gen 은
// ko.common 에 이미 있으므로 얇게 re-export 하고, parser 테스트에서
// 자주 쓰는 소형 Gen 몇 개를 추가한다.
// ══════════════════════════════════════════════════════════════════

object TestHelpers:
  val genChar: Gen[Char] = Common.genChar
  val genString: Gen[String] = Common.genString

  val genNonNegativeInt: Gen[Int] = Gen.int.map(_.abs)
