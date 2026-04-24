package ko.ch05

import ko.common.Gen

// ══════════════════════════════════════════════════════════════════
// 05장 테스트 헬퍼
//
// ko.common 에도 `RNG` 와 `genRNG` 가 있지만, 그것은 Gen/Prop 인프라를
// 돌리기 위한 공용 RNG. 본 챕터의 테스트는 학습자가 구현한
// `ko.ch05.RNG` 를 검증하는 것이 목적이므로, 같은 이름이라도 **이
// 챕터의 RNG 용** genRNG 를 따로 둔다.
//
// 구현은 ko.common.Gen.int 로부터 Int 시드를 뽑아 ko.ch05.RNG.Simple 에
// 넣는 것으로 충분.
// ══════════════════════════════════════════════════════════════════

object TestHelpers:
  val genRNG: Gen[RNG] = Gen.int.map(i => RNG.Simple(i.toLong))
