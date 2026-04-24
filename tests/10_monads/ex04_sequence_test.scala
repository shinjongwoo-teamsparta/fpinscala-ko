package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

// ──────────────────────────────────────────────────────────────────
// sequence / traverse 는 Monad trait 의 combinator 이므로 여러 instance
// 에서 검증한다. Option, List, LazyList, Id 각각에 대해 의미를 확인.
// ──────────────────────────────────────────────────────────────────
class Ex04Test extends PropSuite:

  // ── Option ──
  test("Ex04.sequence — Option 모두 Some")(genIntList): xs =>
    val opts: List[Option[Int]] = xs.map(Some(_))
    assertEquals(Ex01.optionMonad.sequence(opts), Some(xs))

  test("Ex04.sequence — Option 하나라도 None 이면 None")(genIntList): xs =>
    val opts: List[Option[Int]] = xs.map(Some(_)) :+ None
    assertEquals(Ex01.optionMonad.sequence(opts), None)

  // ── List ──
  // List.sequence 는 데카르트 곱. 빈 리스트는 List(List()).
  test("Ex04.sequence — List 작은 예")(Gen.unit(())): _ =>
    val out = Ex03.listMonad.sequence(List(List(1, 2), List(3, 4)))
    assertEquals(out, List(List(1, 3), List(1, 4), List(2, 3), List(2, 4)))

  test("Ex04.sequence — 빈 입력은 unit(Nil)")(Gen.unit(())): _ =>
    assertEquals(Ex01.optionMonad.sequence(List.empty[Option[Int]]), Some(Nil))
    assertEquals(Ex03.listMonad.sequence(List.empty[List[Int]]), List(Nil))

  // ── traverse ──
  test("Ex04.traverse — Option")(genIntList): xs =>
    val out = Ex01.optionMonad.traverse(xs)(i => Some(i + 1))
    assertEquals(out, Some(xs.map(_ + 1)))

  test("Ex04.traverse — Option 하나라도 None 이면 None")(genIntList): xs =>
    val out = Ex01.optionMonad.traverse(xs)(i => if i % 1000 == -12345 then None else Some(i))
    // -12345 mod 1000 = 755 이므로 위 조건은 거짓 → 전부 Some.
    assertEquals(out, Some(xs))

  test("Ex04.traverse — Id 는 그대로 흘려보냄")(genIntList): xs =>
    val out = Id.idMonad.traverse(xs)(i => Id(i * 2))
    assertEquals(out, Id(xs.map(_ * 2)))
