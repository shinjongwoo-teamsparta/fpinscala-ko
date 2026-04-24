package ko.ch05

// ══════════════════════════════════════════════════════════════════
// Exercise 6.7 — RNG.sequence
//
// Rand[A] 의 리스트를 Rand[List[A]] 로 뒤집는다. foldRight + map2 조합이
// 전형. 책 본문은 map2 를 여기서 쓰지만, Ex05.map2 를 import 해서 써도
// 좋고 직접 손으로 풀어도 좋다.
//
// 시그니처
//   def sequence[A](rs: List[Rand[A]]): Rand[List[A]]
// ══════════════════════════════════════════════════════════════════

object Ex06:
  import RNG.Rand

  def sequence[A](rs: List[Rand[A]]): Rand[List[A]] = ???
