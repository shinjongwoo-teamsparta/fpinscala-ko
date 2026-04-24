package ko.ch12

import ko.common.*

// 12장 테스트 공용 유틸.
//
// 원본 fpinscala 에는 iomonad exercise 용 property-based 테스트가 없다.
// 우리는 아래 두 성질을 직접 설계해 검증한다:
//
//   (1) 모나드 법칙(왼쪽 항등 / 오른쪽 항등 / 결합 법칙) 이 runTrampoline
//       / run / freeMonad 에 대해 성립한다.
//   (2) 깊게 중첩된 left-associated flatMap (10,000 단계) 이 StackOverflow
//       없이 동작한다 — 즉 인터프리터가 스택-세이프하다.
//
// 이 helpers 는 깊은 left-associated 프로그램을 만드는 헬퍼와, 간단한
// Console 스크립트를 Thunk 로 번역하는 헬퍼를 제공한다.
object TestHelpers:

  /**
   * `count` 단계의 flatMap 을 "왼쪽으로 중첩" 시킨 Free.
   * runTrampoline 이 꼬리재귀 루프가 아니면 StackOverflow 가 난다.
   *
   *   start.flatMap(f).flatMap(f).flatMap(f) ...   (count 번)
   *
   *     여기서 f = k => Return(k + 1).
   */
  def deeplyNestedFree(count: Int): Free[Function0, Int] =
    val f: Int => Free[Function0, Int] = k => Free.Return(k + 1)
    (0 until count).foldLeft[Free[Function0, Int]](Free.Return(0))((acc, _) =>
      acc.flatMap(f)
    )

  /**
   * Suspend 를 섞은 left-associated 트리. thunk 레벨에서도 스택-세이프해야
   * unsafeRunConsole 이 "forever" 를 버틸 수 있다.
   */
  def deeplyNestedWithSuspend(count: Int): Free[Function0, Int] =
    val f: Int => Free[Function0, Int] = k => Free.Suspend(() => k + 1)
    (0 until count).foldLeft[Free[Function0, Int]](Free.Return(0))((acc, _) =>
      acc.flatMap(f)
    )

  /**
   * Int 생성용 작은 Gen (깊이 조절 파라미터).
   * Gen.choose 는 upper exclusive 라 depth 가 1 이상 1024 이하로 제한된다.
   */
  val genSmallDepth: Gen[Int] = Gen.choose(1, 100)
  val genInt: Gen[Int] = Gen.choose(-100, 100)
