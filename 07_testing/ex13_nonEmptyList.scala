package ko.ch07

// ══════════════════════════════════════════════════════════════════
// Exercise 8.13 — Gen.nonEmptyList
//
// 크기 n 이 주어지면 **최소 1** 이상인 길이의 List[A] 를 뽑는 SGen.
// Ex12.list 와 거의 같지만 n 이 0 이하인 경우를 1 로 올리는 것만 다르다.
//
// 시그니처 (Gen 의 extension)
//   def nonEmptyList: SGen[List[A]]
//
// 구현 스케치
//   SGen(n => Ex05.listOfN(n.max(1), self))
// ══════════════════════════════════════════════════════════════════

object Ex13:
  extension [A](self: Gen[A])
    def nonEmptyList: SGen[List[A]] = ???
