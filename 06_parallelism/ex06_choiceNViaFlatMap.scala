package ko.ch06

// ══════════════════════════════════════════════════════════════════
// Exercise — choiceN 을 flatMap 으로 재정의
//
// 시그니처
//   def choiceNViaFlatMap[A](p: Par[Int])(choices: List[Par[A]]): Par[A]
// ══════════════════════════════════════════════════════════════════

import Nonblocking.Par

object Ex06:
  def choiceNViaFlatMap[A](p: Par[Int])(choices: List[Par[A]]): Par[A] = ???
