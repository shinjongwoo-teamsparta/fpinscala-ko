package ko.ch14

// ══════════════════════════════════════════════════════════════════
// Exercise 15.4 — tally (Monoid 기반 누적 스트림)
//
// 이미 주어진 count 는 "지금까지 통과한 원소 개수" 의 스트림을 내보낸다.
// tally 는 그 일반화 — 원소 자체를 Monoid 로 계속 결합해 나가며 그
// 누적값을 매 step 마다 내보낸다.
//
// 예: Monoid 가 intAddition 이고 입력이 1, 2, 3 이면
//       Output(0) → Output(1) → Output(3) → Output(6) → Result(r)
//     Monoid 가 stringConcat 이고 입력이 "a", "b" 이면
//       Output("") → Output("a") → Output("ab") → Result(r)
//
// 시그니처
//   def tally[O, R](p: Pull[O, R])(using m: Monoid[O]): Pull[O, R]
//
// 힌트
//   Output(m.empty) 먼저 내보낸 뒤, 재귀적으로 total 을 m.combine 로
//   갱신하며 Output(newTotal) >> go(newTotal, tl) 로 이어 간다.
// ══════════════════════════════════════════════════════════════════

object Ex04:
  def tally[O, R](p: Pull[O, R])(using m: Monoid[O]): Pull[O, R] = ???
