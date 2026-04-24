package ko.ch12

import ko.common.{Gen, PropSuite}
import TestHelpers.*

class Ex01Test extends PropSuite:

  // Ex01 은 "unit 은 Return, flatMap 은 FlatMap 생성자로 감싸기만 한다"
  // 는 구조 규칙을 요구한다. 따라서 테스트도 Free 값을 직접 pattern match
  // 해서 모양을 확인한다 — ex02/ex03 의 인터프리터가 아직 `???` 여도
  // 이 테스트는 독립적으로 검증 가능하다.

  test("Ex01 — freeMonad[Function0] 이 소환된다")(Gen.unit(())): _ =>
    val m: Monad[[x] =>> Free[Function0, x]] = summon
    assert(m ne null)

  test("Ex01 — unit(a) 는 Free.Return(a)")(genInt): a =>
    val m: Monad[[x] =>> Free[Function0, x]] = summon
    val fa: Free[Function0, Int] = m.unit(a)
    fa match
      case Free.Return(x) => assertEquals(x, a)
      case other          => fail(s"expected Return($a) but got $other")

  test("Ex01 — fa.flatMap(f) 는 Free.FlatMap(fa, f)")(genInt): a =>
    val fa: Free[Function0, Int] = Free.Return(a)
    val f: Int => Free[Function0, Int] = k => Free.Return(k + 1)
    val result = fa.flatMap(f)
    result match
      case Free.FlatMap(s, g) =>
        // s 가 원본 fa 와 같은 객체여야 한다 (즉시 해석하면 안 됨).
        assert(s eq fa, "flatMap 은 해석 없이 FlatMap 으로 감싸기만 해야 한다")
        // g 는 전달한 f 와 같은 참조여야 한다.
        assert(g.asInstanceOf[AnyRef] eq f.asInstanceOf[AnyRef],
          "flatMap 은 continuation 을 그대로 들고 있어야 한다")
      case other => fail(s"expected FlatMap(fa, f) but got $other")

  // 결합 법칙은 구조 레벨에서 바로 비교하기 어려우므로, "`flatMap` 이
  // 절대로 즉시 해석하지 않는다"는 성질로 대체한다 — 아래 테스트는
  // flatMap(f) 가 f 를 한 번도 호출하지 않아야 한다는 것을 확인한다.
  test("Ex01 — flatMap 은 continuation 을 즉시 실행하지 않는다")(Gen.unit(())): _ =>
    var called = 0
    val f: Int => Free[Function0, Int] = k =>
      called += 1
      Free.Return(k)
    val _ = Free.Return[Function0, Int](42).flatMap(f)
    assertEquals(called, 0)
