package ko.ch14

// ══════════════════════════════════════════════════════════════════
// Exercise 15.5 — slidingMean
//
// Pull[Int, R] 을 받아 "현재까지 본 마지막 n 개" 의 산술평균을 내보내는
// Pull[Double, R] 을 돌려준다. 창(window) 이 아직 n 개가 차지 않았다면
// 현재까지의 원소들만으로 평균을 낸다.
//
// 예) n = 3, 입력이 2, 4, 6, 8 이면
//       Output(2.0)    // window = [2]
//       Output(3.0)    // window = [2, 4]
//       Output(4.0)    // window = [2, 4, 6]
//       Output(6.0)    // window = [4, 6, 8]
//
// 시그니처
//   def slidingMean[R](p: Pull[Int, R], n: Int): Pull[Double, R]
//
// 힌트
//   collection.immutable.Queue[Int] 를 창(window) 으로 쓰면
//   window.size < n 일 때만 append, 그 이상이면 가장 오래된 것부터 drop.
// ══════════════════════════════════════════════════════════════════

object Ex05:
  def slidingMean[R](p: Pull[Int, R], n: Int): Pull[Double, R] = ???
