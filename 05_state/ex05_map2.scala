package ko.ch05

// ══════════════════════════════════════════════════════════════════
// Exercise 6.6 — RNG.map2
//
// 두 Rand 를 받아 결과 둘을 함수 f 로 합친 새 Rand 를 돌려준다. 여기서도
// "RNG 를 한 방향으로 흘려 보내기" 를 지켜야 한다 — ra 가 내놓은 다음
// RNG 를 rb 에 넣는다.
//
// 시그니처
//   def map2[A, B, C](ra: Rand[A], rb: Rand[B])(f: (A, B) => C): Rand[C]
// ══════════════════════════════════════════════════════════════════

object Ex05:
  import RNG.Rand

  def map2[A, B, C](ra: Rand[A], rb: Rand[B])(f: (A, B) => C): Rand[C] = ???
