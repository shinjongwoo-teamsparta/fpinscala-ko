package ko.ch06

import ko.common.Gen
import ko.common.Common as C
import Nonblocking.Par

// ══════════════════════════════════════════════════════════════════
// 06장 테스트 헬퍼
//
// NonblockingSuite 와 동일한 전략: 평가하면 즉시 값이 나오는
// `Par.unit(x)` 들을 Gen 으로 뽑아서 각 연산의 관찰 가능 결과를 검증한다.
// ExecutorService 는 공용 `ko.common.Common.service` (fixed thread pool 4)
// 를 재사용. map2/join 등이 일부 스레드를 점유하지만 테스트 규모가
// 작아 starvation 은 나지 않는다.
// ══════════════════════════════════════════════════════════════════

object TestHelpers:
  val genParBoolean: Gen[Par[Boolean]] = Gen.boolean.map(Par.unit)
  val genParInt: Gen[Par[Int]] = C.genShortNumber.map(Par.unit)
  val genParString: Gen[Par[String]] = C.genString.map(Par.unit)

  val genParParString: Gen[Par[Par[String]]] =
    C.genString.map(s => Par.unit(Par.unit(s)))

  val genListOfParString: Gen[List[Par[String]]] =
    C.genNonEmptyList[Par[String]](genParString)

  // 20개 문자열로 { 0..19 → Par[String] } 맵. key 생성기와 짝지어 쓴다.
  val genMap: Gen[Map[Int, Par[String]]] =
    Gen.listOfN(20, genParString).map: list =>
      list.indices.map(i => i -> list(i)).toMap

  // genMap 과 짝지을 key Par — 반드시 0..19 안에 있어야 lookup 성공.
  val genMapKeyPar: Gen[Par[Int]] = Gen.choose(0, 20).map(Par.unit)
