package ko.ch07

import ko.common.RNG

// ══════════════════════════════════════════════════════════════════
// Exercise 8.9 — Prop.forAll / check / && / || / tag
//
// 지금까지 Gen 을 열심히 만들었으니 이제 실제로 "속성" 을 돌리는
// Prop 쪽을 채운다. opaque type 은 이미 _prop.scala 에 선언돼 있고,
// 여기서 채울 것은 다섯 개:
//
//   def forAll[A](gen: Gen[A])(f: A => Boolean): Prop
//   extension (self: Prop)
//     def check(maxSize, testCases, rng): Result
//     def &&(that: Prop): Prop
//     def ||(that: Prop): Prop
//     def tag(msg: String): Prop
//
// forAll 레퍼런스 구현
//   Prop.randomLazyList(gen)(rng) 로 무한 스트림을 만든다.
//   앞에서 n 개를 뽑아 zip 으로 인덱스를 붙인 뒤 f 로 검사.
//     - f(a) == true     → 다음
//     - f(a) == false    → Falsified(a.toString, 성공 횟수)
//     - 예외 발생        → Falsified(buildMsg(a, e), 성공 횟수)
//   모두 통과하면 Passed.
//
// &&, || 는 `self` 를 먼저 돌려 본 뒤 결과에 따라 that 을 부른다.
// tag 는 Falsified 의 메시지에 prefix 를 붙여 주는 단순 래퍼.
//
// check 는 단순히 Prop 내부 함수를 해당 인자로 호출하는 러너.
// _prop.scala 의 `Prop.build` / `self.run(max, n, rng)` 를 써서
// opaque type 의 내부에 간접 접근할 수 있다.
//
// 주의 — forAll 의 Prop 구성에는 MaxSize 가 쓰이지 않지만, Prop 의
// 시그니처를 맞추기 위해 `(max, n, rng) => ...` 꼴이 돼야 한다.
// ══════════════════════════════════════════════════════════════════

import Prop.*
import Prop.Result.*

object Ex09:
  def forAll[A](gen: Gen[A])(f: A => Boolean): Prop = ???

  extension (self: Prop)
    def check(
      maxSize: MaxSize = MaxSize.fromInt(100),
      testCases: TestCases = TestCases.fromInt(100),
      rng: RNG = RNG.Simple(System.currentTimeMillis)
    ): Result = ???

    def &&(that: Prop): Prop = ???

    def ||(that: Prop): Prop = ???

    def tag(msg: String): Prop = ???
