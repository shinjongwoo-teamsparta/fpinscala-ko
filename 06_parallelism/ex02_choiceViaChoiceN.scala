package ko.ch06

// ══════════════════════════════════════════════════════════════════
// Exercise 7.12 — choice 를 choiceN 으로 재정의
//
// `choice` 는 본래 `Par[Boolean]` 에 대해 두 갈래를 고르는 primitive 였다.
// `choiceN` 이 이미 있으니, `true → 0`, `false → 1` 로 mapping 해서
// `choiceN` 에 위임하면 그만.
//
// 시그니처
//   def choiceViaChoiceN[A](cond: Par[Boolean])(t: Par[A], f: Par[A]): Par[A]
// ══════════════════════════════════════════════════════════════════

import Nonblocking.Par

object Ex02:
  def choiceViaChoiceN[A](cond: Par[Boolean])(t: Par[A], f: Par[A]): Par[A] = ???
