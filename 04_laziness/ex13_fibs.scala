package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.10 — LazyList.fibs
//
// 피보나치 수열(0, 1, 1, 2, 3, 5, 8, ...) 을 담은 무한 LazyList.
//
//   fibs.take(7).toList == List(0, 1, 1, 2, 3, 5, 8)
//
// 힌트: 내부 보조 함수 `go(curr, next) = cons(curr, go(next, curr+next))`
// 를 만들면 자연스럽다.
//
// 원본은 `lazy val fibs` 지만 여기서는 extension 로 노출하기 위해 def.
// 호출부는 `LazyList.fibs`.
//
// 시그니처
//   def fibs: LazyList[Int]
// ══════════════════════════════════════════════════════════════════

extension (ll: LazyList.type)
  def fibs: LazyList[Int] = ???
