package ko.ch06

// ══════════════════════════════════════════════════════════════════
// Exercise 7.11 — choiceN
//
// `choice` 는 두 갈래 분기만 지원했지만, `choiceN` 은 n 갈래를 고른다.
// `Par[Int]` 의 결과 i 를 기다렸다가 `choices(i)` 를 실행해 그 결과를
// 돌려준다.
//
// 규약:
// - 블로킹 금지. 내부는 전부 콜백 체이닝(`p(es)(i => …)`)으로 풀어야 한다.
// - 인덱스가 범위를 넘을 수 있으니 `i % choices.length` 로 감싸기.
//
// 시그니처
//   def choiceN[A](p: Par[Int])(choices: List[Par[A]]): Par[A]
// ══════════════════════════════════════════════════════════════════

import Nonblocking.Par

object Ex01:
  def choiceN[A](p: Par[Int])(choices: List[Par[A]]): Par[A] = ???
