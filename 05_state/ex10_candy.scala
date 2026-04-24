package ko.ch05

// ══════════════════════════════════════════════════════════════════
// Exercise 6.11 — Candy.simulateMachine
//
// Input 리스트 (동전 넣기/손잡이 돌리기의 나열) 를 Machine 위에서 실행.
// 최종적으로 (동전 수, 캔디 수) 를 결과로 내놓는 State[Machine, (Int, Int)]
// 를 돌려준다.
//
// 자판기 규칙
//   1. 잠긴 기계에 동전을 넣으면 풀린다 (단, candies > 0 일 때만).
//   2. 풀린 기계의 손잡이를 돌리면 캔디가 하나 빠지고 다시 잠긴다.
//   3. 잠긴 기계의 손잡이를 돌리거나, 풀린 기계에 동전을 더 넣어도
//      상태는 그대로.
//   4. 캔디가 0 개인 기계는 모든 입력을 무시.
//
// 힌트
//   * Ex09 의 State 콤비네이터 (특히 map/map2/flatMap, unit, sequence)
//     와 — 필요하다면 학습자가 직접 얹을 — modify/get/traverse 를 쓰면
//     `for .. yield` 로 간결하게 풀 수 있다.
//   * 입력 하나마다 Machine 을 갱신하는 순수함수 update 를 먼저 뽑고,
//     inputs.traverse(i => modify(update(i))) 뒤에 get 을 붙이는 흐름.
//
// 시그니처
//   def simulateMachine(inputs: List[Input]): State[Machine, (Int, Int)]
// ══════════════════════════════════════════════════════════════════

object Ex10:
  def simulateMachine(inputs: List[Input]): State[Machine, (Int, Int)] = ???
