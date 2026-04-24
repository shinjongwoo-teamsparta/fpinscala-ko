package ko.ch07

// ══════════════════════════════════════════════════════════════════
// Exercise 8.6 — Gen.flatMap + 동적 길이 listOfN
//
// Gen 을 모나드로 승격시키는 연산 flatMap 을 정의한다. 이어서,
// 원래 길이를 Int 상수로 받던 listOfN 을 **길이 자체도 Gen 에서 뽑는**
// 버전으로 일반화한다.
//
// 시그니처 (Gen 의 extension 으로 붙인다)
//   def flatMap[B](f: A => Gen[B]): Gen[B]
//   def listOfN(size: Gen[Int]): Gen[List[A]]
//
// listOfN(Gen[Int]) 는 size.flatMap 으로 길이를 먼저 꺼낸 뒤,
// Ex05.listOfN(n, self) 로 위임하면 깔끔하다.
//
// 힌트 — Gen 이 opaque type 이라 직접 State.flatMap 에 맡기면 된다.
// map 도 곁들여 두면 이후 exercise 가 자연스러워진다.
// ══════════════════════════════════════════════════════════════════

object Ex06:
  extension [A](self: Gen[A])
    def flatMap[B](f: A => Gen[B]): Gen[B] = ???

    def map[B](f: A => B): Gen[B] = ???

    def listOfN(size: Gen[Int]): Gen[List[A]] = ???
