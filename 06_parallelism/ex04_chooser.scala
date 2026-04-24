package ko.ch06

// ══════════════════════════════════════════════════════════════════
// Exercise 7.13 — chooser (= flatMap / bind)
//
// `choice`, `choiceN`, `choiceMap` 을 하나로 일반화한 것. 앞단 Par 의
// 결과를 받아 "그 다음 어떤 Par 를 돌릴지" 를 함수로 결정한다.
//
// 시그니처
//   def chooser[A, B](p: Par[A])(f: A => Par[B]): Par[B]
//
// 참고: 이 연산은 모나드의 `flatMap` 이기도 하다. _nonblocking.scala 에
// 이미 같은 시그니처의 `flatMap` 이 정의돼 있지만, 이 exercise 는
// 그것을 사용하지 말고 콜백 체이닝으로 직접 구현해 보는 것.
// ══════════════════════════════════════════════════════════════════

import Nonblocking.Par

object Ex04:
  def chooser[A, B](p: Par[A])(f: A => Par[B]): Par[B] = ???
