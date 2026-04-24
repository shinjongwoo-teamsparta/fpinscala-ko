package ko.ch06

// ══════════════════════════════════════════════════════════════════
// Exercise — flatMap 을 join 과 map 으로 구현
//
// 힌트: `join(pa.map(f))`.
//
// 시그니처
//   def flatMapViaJoin[A, B](pa: Par[A])(f: A => Par[B]): Par[B]
// ══════════════════════════════════════════════════════════════════

import Nonblocking.Par

object Ex09:
  def flatMapViaJoin[A, B](pa: Par[A])(f: A => Par[B]): Par[B] = ???
