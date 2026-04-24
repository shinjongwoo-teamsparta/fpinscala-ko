package ko.ch07

import ko.common.RNG

// ══════════════════════════════════════════════════════════════════
// 07장 공용 ADT: Prop
//
// 속성(Property) 은 "주어진 MaxSize, TestCases, RNG 에서 돌려본 결과" 로
// 표현한다.
//
//   opaque type Prop = (MaxSize, TestCases, RNG) => Result
//
// Result 는 세 가지 경우:
//   - Passed            통과. 더 검사할 필요 없음.
//   - Falsified(msg, n) 반례 발견. n 개의 통과 후 msg 로 실패.
//   - Proved            증명됨. (후기 exercise 에서 도메인을 소진할 때 사용.)
//
// 책 8.3 은 `trait Prop { def check: Boolean }` 형태의 **첫 스케치**를
// 먼저 소개한다. 그 단계는 ex03_prop_trait.scala 파일 안에 독립된
// 소형 trait 로 따로 두고, 본 opaque type 은 8.9 이후의 **완성형** 이다.
//
// 학습자가 채워야 할 연산들:
//   - forAll[A](gen: Gen[A])(f: A => Boolean): Prop   ← 기본형 (책 초반)
//   - check(maxSize, testCases, rng): Result          ← runner
//   - &&, ||, tag                                      ← ex09
//
// 주의 — ko.common.Prop 과 이름이 겹치지만 패키지가 달라 충돌하지 않는다.
// ══════════════════════════════════════════════════════════════════

opaque type Prop = (Prop.MaxSize, Prop.TestCases, RNG) => Prop.Result

object Prop:
  opaque type SuccessCount = Int
  object SuccessCount:
    extension (x: SuccessCount) def toInt: Int = x
    def fromInt(x: Int): SuccessCount = x

  opaque type TestCases = Int
  object TestCases:
    extension (x: TestCases) def toInt: Int = x
    def fromInt(x: Int): TestCases = x

  opaque type MaxSize = Int
  object MaxSize:
    extension (x: MaxSize) def toInt: Int = x
    def fromInt(x: Int): MaxSize = x

  opaque type FailedCase = String
  object FailedCase:
    extension (f: FailedCase) def string: String = f
    def fromString(s: String): FailedCase = s

  enum Result:
    case Passed
    case Falsified(failure: FailedCase, successes: SuccessCount)
    case Proved

    def isFalsified: Boolean = this match
      case Passed          => false
      case Falsified(_, _) => true
      case Proved          => false

  /** 내부 구현 헬퍼: 함수 리터럴을 Prop 으로 포장. */
  def apply(f: (TestCases, RNG) => Result): Prop =
    (_, n, rng) => f(n, rng)

  /** `(max, n, rng) => Result` 형태의 함수를 그대로 Prop 으로 올릴 때 쓰는 헬퍼.
   *  opaque type 바깥에서 Prop 을 직접 조립하고 싶을 때 사용.
   */
  def build(f: (MaxSize, TestCases, RNG) => Result): Prop = f

  extension (self: Prop)
    /** Prop 이 내부 함수임을 밝혀주는 접근자.
     *  학습자 구현과 테스트에서 Prop 을 실제로 "돌려 볼 때" 쓴다.
     */
    def run(max: MaxSize, n: TestCases, rng: RNG): Result =
      self(max, n, rng)

  /** 무한 랜덤 샘플 스트림.
   *  forAll 에서 사용하지만, 학습자 구현이 완성되기 전이라도 항상
   *  동작해야 하므로 여기에 일반 유틸로 둔다.
   */
  def randomLazyList[A](g: Gen[A])(rng: RNG): LazyList[A] =
    LazyList.unfold(rng)(rng => Some(g.next(rng)))

  def buildMsg[A](s: A, e: Throwable): String =
    s"test case: $s\n" +
      s"generated an exception: ${e.getMessage}\n" +
      s"stack trace:\n ${e.getStackTrace.mkString("\n")}"
