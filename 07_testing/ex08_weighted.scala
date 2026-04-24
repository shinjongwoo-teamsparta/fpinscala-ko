package ko.ch07

import ko.common.{RNG, State}

// ══════════════════════════════════════════════════════════════════
// Exercise 8.8 — Gen.weighted
//
// union 의 가중치 버전. 두 Gen 각각에 양의 가중치가 붙어 있을 때,
// 가중치에 비례하는 확률로 하나를 고른다.
//
// 시그니처
//   def weighted[A](g1: (Gen[A], Double), g2: (Gen[A], Double)): Gen[A]
//
// 구현 스케치
//   - threshold = |w1| / (|w1| + |w2|)  ← g1 선택 확률
//   - RNG.double 로 [0, 1) 난수 d 를 뽑고, d < threshold 면 g1, 아니면 g2.
//
// 힌트 — RNG.double 을 State[RNG, Double] 로 올린 뒤 flatMap 으로
// 분기하면 된다. ko.common.RNG.double 이 이미 존재.
// ══════════════════════════════════════════════════════════════════

object Ex08:
  def weighted[A](g1: (Gen[A], Double), g2: (Gen[A], Double)): Gen[A] = ???
