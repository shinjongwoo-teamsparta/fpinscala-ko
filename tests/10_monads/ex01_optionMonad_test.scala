package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

// ──────────────────────────────────────────────────────────────────
// Ex01.optionMonad — unit, flatMap, map, map2, 결합/항등 법칙.
//
// `import tm.*` 로 Monad[Option] 의 extension (flatMap, map, map2, …)
// 를 스코프에 불러와야 `fa.flatMap(f)` 같은 표기가 동작한다.
// ──────────────────────────────────────────────────────────────────
class Ex01Test extends PropSuite:
  private val tm = Ex01.optionMonad
  import tm.*

  test("Ex01.optionMonad — unit 은 Some 으로 감싼다")(genInt): n =>
    assertEquals(tm.unit(n), Some(n))

  test("Ex01.optionMonad — Some(n).flatMap(f) == f(n)")(genInt): n =>
    val f: Int => Option[Boolean] = i => Some(i % 2 == 0)
    assertEquals(Some(n).flatMap(f), f(n))

  test("Ex01.optionMonad — None.flatMap(_) == None")(Gen.unit(())): _ =>
    val f: Int => Option[Int] = i => Some(i + 1)
    assertEquals((None: Option[Int]).flatMap(f), None)

  test("Ex01.optionMonad — map")(genInt): n =>
    assertEquals(Some(n).map(_ % 2 == 0), Some(n % 2 == 0))

  test("Ex01.optionMonad — map2")(genInt ** genString):
    case n ** s =>
      assertEquals(Some(n).map2(Some(s))((_, _)), Some((n, s)))

  test("Ex01.optionMonad — 결합 법칙 (associativity)")(genInt): n =>
    val f: Int => Option[Int]    = i => Some(i + 1)
    val g: Int => Option[String] = i => Some(i.toString)
    val fa: Option[Int] = Some(n)
    assertEquals(fa.flatMap(f).flatMap(g), fa.flatMap(a => f(a).flatMap(g)))

  test("Ex01.optionMonad — 좌항등 (left identity)")(genInt): n =>
    val f: Int => Option[String] = i => Some(i.toString)
    assertEquals(tm.unit(n).flatMap(f), f(n))

  test("Ex01.optionMonad — 우항등 (right identity)")(genInt): n =>
    val fa: Option[Int] = Some(n)
    assertEquals(fa.flatMap(tm.unit(_)), fa)
