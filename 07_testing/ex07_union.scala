package ko.ch07

// ══════════════════════════════════════════════════════════════════
// Exercise 8.7 — Gen.union
//
// 두 Gen 중 하나를 50:50 으로 골라서 뽑는 Gen 을 만든다. boolean Gen 이
// 있으니 flatMap 으로 분기하면 끝.
//
// 시그니처
//   def union[A](g1: Gen[A], g2: Gen[A]): Gen[A]
//
// 주의 — Ex05.boolean 과 Ex06.flatMap 이 이미 풀려 있어야 한다.
// (본 파일에서 그 둘을 호출해도 되고, 직접 State 기반으로 풀어도 된다.)
// ══════════════════════════════════════════════════════════════════

object Ex07:
  def union[A](g1: Gen[A], g2: Gen[A]): Gen[A] = ???
