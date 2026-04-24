package ko.ch07

import ko.common.{RNG, State}

// ══════════════════════════════════════════════════════════════════
// Exercise 8.5 — Gen.unit / Gen.boolean / Gen.listOfN
//
// Gen 의 기본 생성자 세 개.
//
//   def unit[A](a: => A): Gen[A]                        // 항상 a 만 뽑는 Gen
//   def boolean: Gen[Boolean]                           // true/false 를 뽑는 Gen
//   def listOfN[A](n: Int, g: Gen[A]): Gen[List[A]]     // 길이 n 인 List 를 뽑는 Gen
//
// unit 은 State.unit, boolean 은 RNG.boolean 을 그대로 올리면 된다.
// listOfN 은 List.fill(n)(g) 로 같은 Gen 을 n 개 만들고 State.sequence 로
// 한 번에 실행하는 것이 교과서적 풀이.
//
// 힌트 — g 는 opaque Gen 이라 직접 State 메소드를 부를 수 없다.
// Gen.apply 로 State 를 Gen 으로, 혹은 State 의 연산을 옮겨 탈 때는
// `g: State[RNG, A]` 로 보일 수 있도록 같은 패키지/opaque 의 내부임을
// 기억하자.
// ══════════════════════════════════════════════════════════════════

object Ex05:
  def unit[A](a: => A): Gen[A] = ???

  def boolean: Gen[Boolean] = ???

  def listOfN[A](n: Int, g: Gen[A]): Gen[List[A]] = ???
