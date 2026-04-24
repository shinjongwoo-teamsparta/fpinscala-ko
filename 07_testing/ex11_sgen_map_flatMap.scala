package ko.ch07

// ══════════════════════════════════════════════════════════════════
// Exercise 8.11 — SGen.map / SGen.flatMap
//
// SGen 은 사실상 "크기에 인덱싱된 Gen" 이다. 따라서 map/flatMap 도 크기
// 인자를 그대로 넘겨 가며 내부 Gen 의 map/flatMap 을 호출하는 식으로
// 짤 수 있다.
//
// 시그니처 (SGen 의 extension)
//   def map[B](f: A => B): SGen[B]
//   def flatMap[B](f: A => SGen[B]): SGen[B]
//
// 책 답안은 flatMap 의 f 가 `A => SGen[B]` 형태. 크기 n 을 밖에서 받아
// f(a) 를 꺼낸 뒤 그 SGen 을 다시 n 으로 평가하는 구조.
//
// 주의 — Ex06.map, Ex06.flatMap (Gen) 이 필요하다. 학습자는 이 파일
// 상단에 `import Ex06.*` 를 넣거나, State 를 직접 써도 된다.
// ══════════════════════════════════════════════════════════════════

object Ex11:
  extension [A](self: SGen[A])
    def map[B](f: A => B): SGen[B] = ???

    def flatMap[B](f: A => SGen[B]): SGen[B] = ???
