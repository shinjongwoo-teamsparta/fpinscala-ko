package ko.ch07

import ko.common.{RNG, State}

// ══════════════════════════════════════════════════════════════════
// Exercise 8.4 — Gen.choose
//
// [start, stopExclusive) 범위의 Int 를 균등에 가까운 분포로 뽑는 Gen 을
// 만든다. RNG.nonNegativeInt 를 가져와 구간 크기로 나눈 나머지를 얹는
// 구현이 가장 간단하다 (모듈로 편향은 책 단계에서는 일단 무시).
//
// 시그니처
//   def choose(start: Int, stopExclusive: Int): Gen[Int]
//
// 힌트 — Gen.apply(s: State[RNG, A]) 가 opaque type 바깥에서 Gen 을
// 만드는 유일한 입구. 따라서 State[RNG, Int] 를 먼저 만들고 Gen(...) 로
// 감싼다. ko.common.RNG 의 nonNegativeInt 를 State 로 올리는 것부터
// 시작하면 된다.
// ══════════════════════════════════════════════════════════════════

object Ex04:
  def choose(start: Int, stopExclusive: Int): Gen[Int] = ???
