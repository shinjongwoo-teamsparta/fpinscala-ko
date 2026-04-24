package ko.ch08

// ══════════════════════════════════════════════════════════════════
// Exercise 9.2 — product 의 법칙
//
// product 는 두 파서를 이어 붙여 (A, B) 쌍을 돌려준다. 쌍은 결합적이지
// 않지만(`((A, B), C) != (A, (B, C))`) "편향을 풀면(unbias)" 법칙들이
// 성립한다.
//
//   법칙 1: 결합 법칙 (associativity)
//     ((a ** b) ** c).map(unbiasL) 과
//     (a ** (b ** c)).map(unbiasR) 는 **같은** Parser[(A, B, C)] 를 낳아야 함.
//
//   법칙 2: product 와 map 의 상호작용
//     a.map(f) ** b.map(g)
//     = (a ** b).map { case (x, y) => (f(x), g(y)) }
//
// 이 파일에서는 위 법칙을 확인할 수 있는 helper 2 개를 정의한다.
//   unbiasL : ((A, B), C) => (A, B, C)
//   unbiasR : (A, (B, C)) => (A, B, C)
//
// 이후 테스트에서 실제 Parser 3 개를 가지고 두 법칙을 검증한다.
// ══════════════════════════════════════════════════════════════════

object Ex02:

  def unbiasL[A, B, C](p: ((A, B), C)): (A, B, C) = ???

  def unbiasR[A, B, C](p: (A, (B, C))): (A, B, C) = ???
