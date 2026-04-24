package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.8 — LazyList.continually
//
// 주어진 값 a 를 "계속" 내놓는 무한 LazyList.
//
//   continually(42).take(3).toList == List(42, 42, 42)
//
// 책의 companion-object 함수를 그대로 재현하기 위해 extension 으로
// `LazyList.type` 에 메서드를 추가한다 — 호출부는 여전히
// `LazyList.continually(a)` 형태.
//
// ※ 무한 평가에 빠지지 않도록 `cons` 의 by-name 특성을 반드시 활용할 것.
// ※ 힌트: `lazy val` 로 자기 자신을 참조하는 한 칸짜리 LazyList 를 만들면
// 메모리도 아낄 수 있다.
//
// 시그니처
//   def continually[A](a: A): LazyList[A]
// ══════════════════════════════════════════════════════════════════

extension (ll: LazyList.type)
  def continually[A](a: A): LazyList[A] = ???
