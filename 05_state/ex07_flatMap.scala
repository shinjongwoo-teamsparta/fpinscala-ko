package ko.ch05

// ══════════════════════════════════════════════════════════════════
// Exercise 6.8 — RNG.flatMap
//
// 앞의 Rand 결과에 따라 "다음에 쓸 Rand" 를 골라 이어 붙이는 콤비네이터.
// map/map2 와 달리 f 가 값 A 에 따라 동적으로 Rand[B] 를 결정할 수 있다.
//
// 테스트에서는 이 flatMap 위에 nonNegativeLessThan 을 올려 0 <= i < n
// 을 보장하는지 검증한다.
//
// 시그니처
//   def flatMap[A, B](r: Rand[A])(f: A => Rand[B]): Rand[B]
// ══════════════════════════════════════════════════════════════════

object Ex07:
  import RNG.Rand

  def flatMap[A, B](r: Rand[A])(f: A => Rand[B]): Rand[B] = ???
