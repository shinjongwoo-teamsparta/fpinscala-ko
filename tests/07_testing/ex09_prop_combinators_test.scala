package ko.ch07

import ko.common.{Gen as CGen, PropSuite}
import ko.common.Gen.`**`
import ko.common.RNG as CRNG
import ko.ch07.Prop.{FailedCase, MaxSize, TestCases, SuccessCount}
import ko.ch07.Prop.Result.*
import TestHelpers.*

class Ex09Test extends PropSuite:
  import Ex09.{forAll, check, `&&`, `||`, tag}

  // 항상 참인 속성: forAll 은 Passed 로 끝나야 한다.
  test("Ex09.forAll + check — 항상 참인 속성은 Passed")(genRNG): rng =>
    val p = forAll(Ex05.unit(42))(_ == 42)
    val result = p.check(rng = rng)
    result match
      case Passed => ()
      case other  => fail(s"expected Passed, got $other")

  // 항상 거짓인 속성: forAll 은 Falsified 로 끝난다.
  test("Ex09.forAll + check — 항상 거짓인 속성은 Falsified")(genRNG): rng =>
    val p = forAll(Ex05.unit(42))(_ == 43)
    assert(p.check(rng = rng).isFalsified, "should be falsified")

  // 예외를 던지는 속성도 Falsified 로 처리되어야 한다.
  test("Ex09.forAll + check — 예외도 Falsified")(genRNG): rng =>
    val p = forAll(Ex05.unit(0))(_ => throw new RuntimeException("boom"))
    assert(p.check(rng = rng).isFalsified, "exception should falsify prop")

  // && / || 의 네 가지 진리표.
  test("Ex09.&& — 진리표 (true && true)")(genRNG): rng =>
    val p1 = forAll(Ex05.unit(1))(_ > 0)
    val p2 = forAll(Ex05.unit(2))(_ > 0)
    assert(!(p1 && p2).check(rng = rng).isFalsified)

  test("Ex09.&& — 한 쪽이 false 면 전체 false (true && false)")(genRNG): rng =>
    val p1 = forAll(Ex05.unit(1))(_ > 0)
    val p2 = forAll(Ex05.unit(2))(_ < 0)
    assert((p1 && p2).check(rng = rng).isFalsified)

  test("Ex09.&& — (false && true) 도 false")(genRNG): rng =>
    val p1 = forAll(Ex05.unit(1))(_ < 0)
    val p2 = forAll(Ex05.unit(2))(_ > 0)
    assert((p1 && p2).check(rng = rng).isFalsified)

  test("Ex09.|| — (false || true) 는 true")(genRNG): rng =>
    val p1 = forAll(Ex05.unit(1))(_ < 0)
    val p2 = forAll(Ex05.unit(2))(_ > 0)
    assert(!(p1 || p2).check(rng = rng).isFalsified)

  test("Ex09.|| — (false || false) 는 false")(genRNG): rng =>
    val p1 = forAll(Ex05.unit(1))(_ < 0)
    val p2 = forAll(Ex05.unit(2))(_ < 0)
    assert((p1 || p2).check(rng = rng).isFalsified)

  // tag 는 Falsified 메시지를 감싼다. 성공 결과에는 영향 없음.
  test("Ex09.tag — 성공은 그대로 Passed")(genRNG): rng =>
    val p = forAll(Ex05.unit(1))(_ > 0).tag("my-tag")
    assert(!p.check(rng = rng).isFalsified)

  test("Ex09.tag — 실패 메시지에 prefix 가 붙는다")(genRNG): rng =>
    val p = forAll(Ex05.unit(1))(_ < 0).tag("my-tag")
    p.check(rng = rng) match
      case Falsified(msg, _) =>
        assert(msg.string.contains("my-tag"), s"tag missing from message: ${msg.string}")
      case other => fail(s"expected Falsified, got $other")
