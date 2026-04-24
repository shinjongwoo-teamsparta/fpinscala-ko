package ko.ch12

import ko.common.{Gen, PropSuite}
import TestHelpers.*

class Ex03Test extends PropSuite:

  // 책 본문의 `run` 은 Monad[F] 위에서 동작하는 가장 일반적인 인터프리터.
  // 우리는 F 로 Option / List / Function0 를 넣어 각각 기대하는 결과를
  // 얻는지 확인한다. (Par 의존성을 피하기 위해 이 셋만 사용.)

  test("Ex03 — run[Option](Return(a)) == Some(a)")(genInt): a =>
    val fa: Free[Option, Int] = Free.Return(a)
    assertEquals(Ex03.run(fa), Some(a))

  test("Ex03 — run[Option](Suspend(Some(a))) == Some(a)")(genInt): a =>
    val fa: Free[Option, Int] = Free.Suspend(Some(a))
    assertEquals(Ex03.run(fa), Some(a))

  test("Ex03 — run[Option](Suspend(None)) == None")(Gen.unit(())): _ =>
    val fa: Free[Option, Int] = Free.Suspend(None)
    assertEquals(Ex03.run(fa), None)

  test("Ex03 — flatMap 체인: Some 이 섞여 있으면 전개")(genInt): a =>
    val fa: Free[Option, Int] =
      Free.Suspend(Some(a)).flatMap(x => Free.Suspend(Some(x + 1)))
    assertEquals(Ex03.run(fa), Some(a + 1))

  test("Ex03 — flatMap 체인: 중간에 None 이면 전파")(genInt): a =>
    val fa: Free[Option, Int] =
      Free
        .Suspend(Some(a))
        .flatMap(_ => Free.Suspend(Option.empty[Int]))
        .flatMap(x => Free.Return(x + 1))
    assertEquals(Ex03.run(fa), None)

  // List 로 해석하면 비결정적 계산이 된다.
  test("Ex03 — run[List]: 모든 조합이 열거된다")(Gen.unit(())): _ =>
    val fa: Free[List, Int] =
      Free.Suspend(List(1, 2)).flatMap(x => Free.Suspend(List(10, 20)).map(y => x + y))
    assertEquals(Ex03.run(fa).sorted, List(11, 12, 21, 22).sorted)

  // Function0 위의 run 은 runTrampoline 과 결과가 같아야 한다.
  // (Function0.flatMap 은 스택-세이프하지 않으니 여기서는 얕게 테스트.)
  test("Ex03 — run[Function0] 도 Return/Suspend 를 평가한다")(genInt): a =>
    val fa: Free[Function0, Int] = Free.Return(a).flatMap(x => Free.Suspend(() => x + 1))
    assertEquals(Ex03.run(fa)(), a + 1)
