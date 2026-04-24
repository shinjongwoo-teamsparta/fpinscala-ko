package ko.ch06

// ══════════════════════════════════════════════════════════════════
// Exercise 7.14 — join
//
// "Par 를 내놓는 Par" 를 한 번 납작하게 편다. `Par[Par[A]]` 를 받아
// 바깥 Par 를 돌려 나온 `Par[A]` 를 다시 돌려 `A` 를 콜백으로 넘긴다.
//
// 규약: 블로킹 금지, 순수 콜백 체이닝.
//
// 시그니처
//   def join[A](ppa: Par[Par[A]]): Par[A]
// ══════════════════════════════════════════════════════════════════

import Nonblocking.Par

object Ex07:
  def join[A](ppa: Par[Par[A]]): Par[A] = ???
