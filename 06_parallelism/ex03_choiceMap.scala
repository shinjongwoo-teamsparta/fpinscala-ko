package ko.ch06

// ══════════════════════════════════════════════════════════════════
// Exercise — choiceMap
//
// 갈래를 List 가 아닌 Map 으로 일반화. `Par[K]` 의 결과를 key 로
// `choices` 에서 Par 를 골라 실행.
//
// 시그니처
//   def choiceMap[K, V](key: Par[K])(choices: Map[K, Par[V]]): Par[V]
// ══════════════════════════════════════════════════════════════════

import Nonblocking.Par

object Ex03:
  def choiceMap[K, V](key: Par[K])(choices: Map[K, Par[V]]): Par[V] = ???
