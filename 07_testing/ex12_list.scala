package ko.ch07

// ══════════════════════════════════════════════════════════════════
// Exercise 8.12 — Gen.list (SGen 버전)
//
// 크기 n 이 주어지면 길이 n 인 List[A] 를 뽑는 SGen 으로 만드는 변환.
// 앞에서 만든 Ex05.listOfN 을 크기별로 호출만 하면 된다.
//
// 시그니처 (Gen 의 extension)
//   def list: SGen[List[A]]
//
// 구현 스케치
//   SGen(n => Ex05.listOfN(n, self))
// ══════════════════════════════════════════════════════════════════

object Ex12:
  extension [A](self: Gen[A])
    def list: SGen[List[A]] = ???
