package ko.ch05

// ══════════════════════════════════════════════════════════════════
// 05장 공용 ADT: 의사난수 생성기 (Pseudo-Random Number Generator)
//
// RNG 는 "현재 상태를 받아 값과 다음 상태를 돌려주는" 순수 함수.
// 각 exercise 는 이 RNG 위에 nonNegativeInt, double, intDouble, ints,
// map, map2, sequence, flatMap 등을 하나씩 쌓아 올린다.
//
// 책이 이미 정의한 것 — trait RNG 의 nextInt 시그니처, Simple 의 구체적
// 선형 합동 구현(LCG), 타입 별칭 Rand, unit, map 예제 — 은 전부 이 파일에
// 유지한다. 학습자가 채울 부분은 exNN_*.scala 의 extension/object 안에.
//
// 주의: ko.common 에도 같은 이름의 RNG 가 Gen/Prop 인프라용으로 정의돼
// 있다. 이 파일의 RNG 는 `ko.ch05.RNG` 이며 그쪽과 패키지로 분리되어
// 이름이 겹쳐도 충돌하지 않는다.
// ══════════════════════════════════════════════════════════════════

trait RNG:
  /** 의사난수 Int 하나와, 다음 호출에 쓸 RNG 상태를 함께 반환. */
  def nextInt: (Int, RNG)

object RNG:
  // NB — 책 본문에서는 이 구현을 SimpleRNG 로 불렀다.
  case class Simple(seed: Long) extends RNG:
    def nextInt: (Int, RNG) =
      // 선형 합동 생성기(LCG). `&` 는 bitwise AND — 새 시드를 48비트로
      // 잘라낸다. `>>>` 는 부호 없는 오른쪽 시프트 — 상위 32비트를
      // 잘라서 Int 로 만든다.
      val newSeed = (seed * 0x5DEECE66DL + 0xBL) & 0xFFFFFFFFFFFFL
      val nextRNG = Simple(newSeed)
      val n = (newSeed >>> 16).toInt
      (n, nextRNG)

  /** 난수 액션을 "RNG 를 소비해 A 와 다음 RNG 를 내놓는 함수" 로 본 타입. */
  type Rand[+A] = RNG => (A, RNG)

  /** nextInt 를 Rand[Int] 로 그대로 본뜬 값. 책 예제. */
  val int: Rand[Int] = _.nextInt

  /** 상태를 건드리지 않고 상수만 돌려주는 액션. 책 예제. */
  def unit[A](a: A): Rand[A] =
    rng => (a, rng)

  /** Rand[A] 를 함수로 엮어 Rand[B] 로 변환. 책 예제. */
  def map[A, B](s: Rand[A])(f: A => B): Rand[B] =
    rng =>
      val (a, rng2) = s(rng)
      (f(a), rng2)
