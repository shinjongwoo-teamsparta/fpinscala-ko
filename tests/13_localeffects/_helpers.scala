package ko.ch13

import ko.common.Gen
import ko.common.Common as C

// ══════════════════════════════════════════════════════════════════
// 13장 테스트 헬퍼
//
// ST 는 `run` 을 통해서만 값을 꺼낼 수 있는데, `run` 이 요구하는 람다는
// `[s] => () => ST[s, A]` 꼴의 **S 에 대해 다형** 이어야 한다. 테스트
// 쪽에서도 이 형태를 맞춰 줘야 하므로 간편한 래퍼 `runPoly` 를 둔다.
//
// 또한 퀵소트 검증용 Gen.intList 를 여기 집중시켜 각 exercise 테스트가
// 같은 입력 분포를 보도록 맞춘다.
// ══════════════════════════════════════════════════════════════════

object TestHelpers:
  // 길이 0..20 의 Int 리스트. 음수/양수/중복이 섞이도록 Gen.int 를 그대로.
  val genIntList: Gen[List[Int]] = C.genIntList

  // 더 다양한 길이 분포가 필요할 때 쓰는 보조 Gen (0..50).
  val genMediumIntList: Gen[List[Int]] =
    for
      n <- Gen.choose(0, 50)
      xs <- Gen.listOfN(n, Gen.int)
    yield xs
