package ko.ch14

// ══════════════════════════════════════════════════════════════════
// Exercise 15.2 — Pull.iterate
//
// 초깃값 initial 과 함수 f 가 주어졌을 때 initial, f(initial),
// f(f(initial)), ... 을 끝없이 내보내는 무한 Pull 을 만든다.
// 결과 타입은 Nothing — 절대 끝나지 않으므로.
//
// 시그니처
//   def iterate[O](initial: O)(f: O => O): Pull[O, Nothing]
//
// 힌트
//   Output(initial) >> iterate(f(initial))(f).
//   무한 재귀지만 Pull.>> 의 지연 평가 덕분에 값만 꺼낼 때는 안전하다.
// ══════════════════════════════════════════════════════════════════

object Ex02:
  def iterate[O](initial: O)(f: O => O): Pull[O, Nothing] = ???
