package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex02Test extends PropSuite:

  private given F: Applicative[Option] = Applicative.optionMonad

  test("Ex02.sequence — 모두 Some 이면 Some(List)")(genIntList): xs =>
    val os: List[Option[Int]] = xs.map(Some(_))
    assertEquals(Ex02.sequence(F)(os), Some(xs))

  test("Ex02.sequence — 하나라도 None 이면 None")(genIntList): xs =>
    if xs.nonEmpty then
      val os: List[Option[Int]] = xs.map(Some(_))
      val withNone = os.updated(0, None)
      assertEquals(Ex02.sequence(F)(withNone), None)

  test("Ex02.traverse — 단순 f 적용")(genIntList): xs =>
    assertEquals(
      Ex02.traverse(F)(xs)(x => Some(x * 2)),
      Some(xs.map(_ * 2))
    )

  test("Ex02.traverse — f 가 None 을 내면 전체 None")(genIntList): xs =>
    if xs.nonEmpty then
      assertEquals(Ex02.traverse(F)(xs)(_ => None: Option[Int]), None)

  test("Ex02.replicateM — n=0 은 Some(Nil)")(Gen.unit(())): _ =>
    assertEquals(Ex02.replicateM(F)(0, Some(1)), Some(List()))

  test("Ex02.replicateM — n 번 반복")(Gen.choose(0, 8) ** genSmallInt):
    case n ** x =>
      assertEquals(Ex02.replicateM(F)(n, Some(x)), Some(List.fill(n)(x)))

  test("Ex02.replicateM — 원소가 None 이면 n≥1 부터 None")(Gen.choose(1, 5)): n =>
    assertEquals(Ex02.replicateM(F)(n, None: Option[Int]), None)

  test("Ex02.product — 양쪽 Some")(genSmallInt ** genSmallInt):
    case a ** b =>
      assertEquals(Ex02.product(F)(Some(a), Some(b)), Some((a, b)))

  test("Ex02.product — 한쪽 None")(genSmallInt): a =>
    assertEquals(Ex02.product(F)(Some(a), None: Option[Int]), None)
    assertEquals(Ex02.product(F)(None: Option[Int], Some(a)), None)
