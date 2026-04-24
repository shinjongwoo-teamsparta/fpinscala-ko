package ko.ch05

// ══════════════════════════════════════════════════════════════════
// 05장 공용 ADT: 캔디 디스펜서 (Candy Dispenser) 상태 기계
//
// State[Machine, _] 를 실제로 쓰는 마무리 예제. 동전을 넣고(Coin) 손잡이를
// 돌려(Turn) 캔디를 꺼내는 자판기의 규칙:
//
//   * 동전을 넣으면 잠겨 있던 기계는 풀린다 (candies > 0 일 때만).
//   * 풀린 기계에서 손잡이를 돌리면 캔디가 하나 빠지고 다시 잠긴다.
//   * 잠긴 기계의 손잡이를 돌리거나, 풀린 기계에 동전을 더 넣어도 무시.
//   * 캔디가 0 개면 모든 입력을 무시.
//
// 학습자가 채울 것은 Candy.simulateMachine — State.traverse / State.modify
// / State.get 같은 05장 도구들을 합성해 자판기를 흉내낸다.
// ══════════════════════════════════════════════════════════════════

enum Input:
  case Coin, Turn

case class Machine(locked: Boolean, candies: Int, coins: Int)
