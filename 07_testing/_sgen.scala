package ko.ch07

// ══════════════════════════════════════════════════════════════════
// 07장 공용 ADT: SGen (Sized Generator)
//
// 책 8.10 부터 등장. Gen 은 "무조건 하나의 분포에서 값을 뽑는" 타입인데,
// 테스트에서 자주 필요한 것은 "크기 n 에 따라 분포가 달라지는 Gen" —
// 예컨대 길이 n 인 List 를 뽑고 싶다. 이를 타입으로 명시한 것이 SGen.
//
//   opaque type SGen[+A] = Int => Gen[A]
//
// 학습자가 채울 부분:
//   - Gen[A] 에서 SGen[A] 로 올리는 unsized (ex10)
//   - SGen 자체의 map / flatMap (ex11)
//   - Gen 에서 SGen 으로 가는 list / nonEmptyList (ex12, ex13)
// ══════════════════════════════════════════════════════════════════

opaque type SGen[+A] = Int => Gen[A]

object SGen:
  /** Int 크기를 받아 Gen 을 뱉는 함수를 SGen 으로 포장. */
  def apply[A](f: Int => Gen[A]): SGen[A] = f

  extension [A](self: SGen[A])
    /** 크기 n 에 대응하는 Gen 을 꺼낸다. */
    def apply(n: Int): Gen[A] = self(n)
