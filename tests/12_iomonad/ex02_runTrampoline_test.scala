package ko.ch12

import ko.common.{Gen, PropSuite}
import TestHelpers.*

class Ex02Test extends PropSuite:

  test("Ex02 — runTrampoline(Return(a)) == a")(genInt): a =>
    assertEquals(Ex02.runTrampoline(Free.Return(a)), a)

  test("Ex02 — runTrampoline(Suspend(() => a)) == a")(genInt): a =>
    val fa: Free[Function0, Int] = Free.Suspend(() => a)
    assertEquals(Ex02.runTrampoline(fa), a)

  test("Ex02 — Return(a).flatMap(x => Return(x+1)) == a+1")(genInt): a =>
    val fa: Free[Function0, Int] = Free.Return(a).flatMap(x => Free.Return(x + 1))
    assertEquals(Ex02.runTrampoline(fa), a + 1)

  test("Ex02 — side-effect 는 Suspend 시점에만 1 회 실행")(genInt): a =>
    var count = 0
    val fa: Free[Function0, Int] = Free.Suspend: () =>
      count += 1
      a * 2
    // 아직 해석 안 했으니 실행 안 됐어야 함.
    assertEquals(count, 0)
    val r = Ex02.runTrampoline(fa)
    assertEquals(r, a * 2)
    assertEquals(count, 1)

  // 스택-세이프 — left-associated flatMap 만 단위로 10,000 단계.
  // runTrampoline 이 @tailrec 루프가 아니면 여기서 StackOverflow.
  test("Ex02 — 10,000 단계 left-nested flatMap 이 스택-세이프")(Gen.unit(())): _ =>
    val depth = 10000
    val fa = deeplyNestedFree(depth)
    assertEquals(Ex02.runTrampoline(fa), depth)

  test("Ex02 — Suspend 가 섞여도 스택-세이프")(Gen.unit(())): _ =>
    val depth = 10000
    val fa = deeplyNestedWithSuspend(depth)
    assertEquals(Ex02.runTrampoline(fa), depth)
