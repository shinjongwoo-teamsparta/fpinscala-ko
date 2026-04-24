package ko.ch06

// ══════════════════════════════════════════════════════════════════
// Exercise — join 을 flatMap 으로 구현
//
// 힌트: `ppa.flatMap(identity)`.
//
// 시그니처
//   def joinViaFlatMap[A](ppa: Par[Par[A]]): Par[A]
// ══════════════════════════════════════════════════════════════════

import Nonblocking.Par

object Ex08:
  def joinViaFlatMap[A](ppa: Par[Par[A]]): Par[A] = ???
