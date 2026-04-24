package ko.ch07

import ko.common.Gen as CGen
import ko.common.RNG

// ══════════════════════════════════════════════════════════════════
// 07장 테스트 헬퍼
//
// 이 챕터의 핵심 난점은 "학습자가 만드는 Gen/Prop/SGen 을 검증하되,
// 검증 자체는 이미 잘 돌아가는 **인프라 쪽 Gen/Prop** 으로 돌린다" 는
// 이중 구조다. 같은 이름이 두 개 있기 때문에 테스트 파일은
//
//   import ko.common.{Gen as CGen, PropSuite}   ← 인프라 (채점용)
//   import ko.ch07.Gen as LGen                  ← 학습자 ADT
//
// 처럼 alias 를 써서 부르는 것을 권장한다. 본 helpers 파일은
// **학습자가 구현해야 할 필요 없이 인프라만으로 돌려야 하는 값들** 만
// 모아 둔다.
//
// 주의 — 여기의 Gen 은 전부 ko.common 쪽(CGen)이다. 학습자 Gen 은 아직
// 비어 있을 수 있으므로 helpers 에서 학습자 Gen 을 쓰면 컴파일/실행이
// 꼬인다.
// ══════════════════════════════════════════════════════════════════

object TestHelpers:
  /** 테스트 안에서 학습자 Gen 을 돌릴 때 쓸 RNG 시드를 생성하는
   *  인프라 Gen. ko.common.RNG 기반.
   */
  val genRNG: CGen[RNG] = CGen.int.map(i => RNG.Simple(i.toLong))

  /** 테스트에서 학습자 Gen 을 "여러 번 굴려 리스트를 만들 때" 쓸 길이. */
  val genShortLen: CGen[Int] = CGen.choose(1, 50)

  /** 학습자 Gen 을 n 번 실행해 scala.collection.List[A] 로 뽑아 보는 헬퍼.
   *  본 챕터 테스트는 `학습자 Gen.next(rng)` 가 기대한 분포를 만들어
   *  내는지 확인하는 용도로 이 헬퍼를 반복 호출한다.
   */
  def sampleN[A](g: ko.ch07.Gen[A], n: Int, rng: RNG): List[A] =
    import ko.ch07.Gen.next
    @annotation.tailrec
    def loop(i: Int, r: RNG, acc: List[A]): List[A] =
      if i <= 0 then acc.reverse
      else
        val (a, r2) = g.next(r)
        loop(i - 1, r2, a :: acc)
    loop(n, rng, Nil)
