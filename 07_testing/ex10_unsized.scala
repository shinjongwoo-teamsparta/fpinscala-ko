package ko.ch07

// ══════════════════════════════════════════════════════════════════
// Exercise 8.10 — Gen.unsized
//
// 크기와 무관한 Gen 을 SGen 으로 올리는 가장 단순한 변환. 크기가 뭐든
// 항상 같은 Gen 을 돌려주면 된다.
//
// 시그니처 (Gen 의 extension)
//   def unsized: SGen[A]
//
// 힌트 — SGen 은 `Int => Gen[A]` 인 opaque type. SGen.apply 로 포장해
// `_ => self` 만 넘기면 끝.
// ══════════════════════════════════════════════════════════════════

object Ex10:
  extension [A](self: Gen[A])
    def unsized: SGen[A] = ???
