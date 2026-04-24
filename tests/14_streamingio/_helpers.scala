package ko.ch14

import ko.common.Gen
import ko.common.Common as C

// ══════════════════════════════════════════════════════════════════
// 14장 테스트 헬퍼
//
// 원본 src/test 에는 streamingio 테스트가 없어 이 챕터의 검증은 전부
// Gen 기반 property 로 구성한다. "Pull 로 만든 순수 변환이 scala 표준
// List 에 적용한 같은 변환과 동등한가" 를 확인하는 식.
//
// 제공
//   intListToPull      : List[Int] → Pull[Int, Unit]
//   genIntListAndPull  : (List[Int], Pull[Int, Unit]) 짝 (같은 원소열)
//   smallInt / smallN  : 취향대로 쓸 작은 Int / 자연수 Gen
// ══════════════════════════════════════════════════════════════════

object TestHelpers:
  /** 표준 List[Int] 를 출력이 그 원소열인 Pull 로. */
  def intListToPull(xs: List[Int]): Pull[Int, Unit] =
    Pull.fromList(xs)

  val genIntList: Gen[List[Int]] = C.genIntList

  val genIntListAndPull: Gen[(List[Int], Pull[Int, Unit])] =
    genIntList.map(xs => (xs, intListToPull(xs)))

  // 조건 함수 (takeWhile/dropWhile/exists) 를 돌릴 때 쓰는 고정 predicate 셋.
  // 무작위 predicate 을 generate 하지 않고, "항상 pass · 항상 fail · 짝수 ·
  // 음수" 등 의미 있는 후보만 돌려 테스트 재현성을 확보.
  val predicates: List[(String, Int => Boolean)] = List(
    "항상 true" -> (_ => true),
    "항상 false" -> (_ => false),
    "짝수" -> (x => x % 2 == 0),
    "양수" -> (x => x > 0),
    ">10" -> (x => x > 10),
  )

  val genSmallPositive: Gen[Int] = Gen.choose(1, 10)
  val genNonNegative: Gen[Int] = Gen.choose(0, 15)
