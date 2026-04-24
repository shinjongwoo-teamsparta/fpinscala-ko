package ko.ch14

// ══════════════════════════════════════════════════════════════════
// Exercise 15.6 — count/tally/slidingMean 를 mapAccumulate 로 재작성
//
// Pull 에 이미 예제로 주어진 mapAccumulate 로
//   countViaMapAccumulate        : count 의 대안 구현
//   tallyViaMapAccumulate        : tally 의 대안 구현
//   slidingMeanViaMapAccumulate  : slidingMean 의 대안 구현
// 을 만든다.
//
// 세 구현 모두 동작은 Ex04 / Ex05 / 기본 count 와 동일해야 하며, 특히
// **맨 처음 Output(초깃값)** — count 는 0, tally 는 m.empty — 을 잊지 말 것.
//
// 시그니처
//   def countViaMapAccumulate[O, R](p: Pull[O, R]): Pull[Int, R]
//   def tallyViaMapAccumulate[O, R](p: Pull[O, R])(using m: Monoid[O]): Pull[O, R]
//   def slidingMeanViaMapAccumulate[R](p: Pull[Int, R], n: Int): Pull[Double, R]
//
// 힌트
//   mapAccumulate 는 "상태 S + 각 원소" 를 받아 "(새 상태, 새 원소)" 를
//   내놓는 함수 f 를 받는다. 결과가 (S, R) 이라 map(_(1)) 로 R 만 취한다.
// ══════════════════════════════════════════════════════════════════

object Ex06:
  def countViaMapAccumulate[O, R](p: Pull[O, R]): Pull[Int, R] = ???

  def tallyViaMapAccumulate[O, R](p: Pull[O, R])(using m: Monoid[O]): Pull[O, R] = ???

  def slidingMeanViaMapAccumulate[R](p: Pull[Int, R], n: Int): Pull[Double, R] = ???
