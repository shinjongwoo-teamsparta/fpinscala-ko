package ko.ch06

// ══════════════════════════════════════════════════════════════════
// Exercise — choice 를 flatMap(chooser) 으로 재정의
//
// 주의: 원본 테스트가 기대하는 인자 순서는 `(f, t)` 이다 —
// `p.flatMap(b => if b then t else f)` 처럼 true 일 때 t, false 일 때 f.
//
// 시그니처
//   def choiceViaFlatMap[A](p: Par[Boolean])(f: Par[A], t: Par[A]): Par[A]
// ══════════════════════════════════════════════════════════════════

import Nonblocking.Par

object Ex05:
  def choiceViaFlatMap[A](p: Par[Boolean])(f: Par[A], t: Par[A]): Par[A] = ???
