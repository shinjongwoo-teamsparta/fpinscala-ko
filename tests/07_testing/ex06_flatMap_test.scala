package ko.ch07

import ko.common.{Gen as CGen, PropSuite}
import ko.common.Gen.`**`
import ko.ch07.Gen.next
import TestHelpers.*

class Ex06Test extends PropSuite:
  import Ex05.{unit, boolean, listOfN}
  import Ex06.{flatMap, map, listOfN as listOfNGen}

  // flatMap 이 모나드 right-identity 를 지키는지 (Gen[A].flatMap(unit) == Gen[A]).
  test("Ex06.flatMap — right identity (g.flatMap(unit) ≡ g)")(CGen.int ** genRNG):
    case n ** rng =>
      val g = unit(n)
      val (a1, _) = g.flatMap(unit).next(rng)
      assertEquals(a1, n)

  // flatMap 으로 짝/홀 판별 Gen 만들기.
  test("Ex06.flatMap — A => Gen[B] 로 적절히 변환")(CGen.int ** genRNG):
    case n ** rng =>
      val g = unit(n).flatMap(i => unit(i % 2 == 0))
      val (isEven, _) = g.next(rng)
      assertEquals(isEven, n % 2 == 0)

  // map 은 flatMap 으로 유도되는 전형. 여기서는 값 변환만 확인.
  test("Ex06.map — 값 변환")(CGen.int ** genRNG):
    case n ** rng =>
      val (a, _) = unit(n).map(_ + 1).next(rng)
      assertEquals(a, n + 1)

  // 동적 길이 listOfN: Gen[Int] 로부터 길이를 뽑아 쓴다.
  test("Ex06.listOfN(Gen[Int]) — 뽑힌 길이가 실제 리스트 길이")(CGen.choose(0, 30) ** genRNG):
    case n ** rng =>
      val (xs, _) = boolean.listOfNGen(unit(n)).next(rng)
      assertEquals(xs.length, n)
