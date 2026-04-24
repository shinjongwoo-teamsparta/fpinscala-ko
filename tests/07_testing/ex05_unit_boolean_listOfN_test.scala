package ko.ch07

import ko.common.{Gen as CGen, PropSuite}
import ko.common.Gen.`**`
import ko.ch07.Gen.next
import TestHelpers.*

class Ex05Test extends PropSuite:
  import Ex05.{unit, boolean, listOfN}

  // unit 은 몇 번을 굴려도 항상 같은 값을 내놓는다.
  test("Ex05.unit — RNG 상관없이 상수를 반환")(CGen.int ** genRNG):
    case n ** rng =>
      val g = unit(n)
      val (a1, rng1) = g.next(rng)
      val (a2, _) = g.next(rng1)
      assertEquals(a1, n)
      assertEquals(a2, n)

  // boolean 을 여러 번 뽑으면 true/false 가 둘 다 나와야 한다.
  test("Ex05.boolean — true/false 둘 다 나온다")(genRNG): rng =>
    val xs = sampleN(boolean, 200, rng)
    assert(xs.contains(true), "boolean Gen produced only false")
    assert(xs.contains(false), "boolean Gen produced only true")

  // listOfN 길이 검사.
  test("Ex05.listOfN — 정확히 n 개를 뽑는다")(CGen.choose(0, 30) ** genRNG):
    case n ** rng =>
      val (xs, _) = listOfN(n, boolean).next(rng)
      assertEquals(xs.length, n)

  // listOfN 원소가 기반 Gen 의 분포를 따른다.
  test("Ex05.listOfN — 원소 타입이 기반 Gen 의 분포")(genRNG): rng =>
    val (xs, _) = listOfN(50, unit(42)).next(rng)
    assertEquals(xs, scala.collection.immutable.List.fill(50)(42))

  // 빈 리스트 케이스.
  test("Ex05.listOfN — n=0 은 빈 리스트")(genRNG): rng =>
    val (xs, _) = listOfN(0, boolean).next(rng)
    assertEquals(xs, scala.collection.immutable.Nil)
