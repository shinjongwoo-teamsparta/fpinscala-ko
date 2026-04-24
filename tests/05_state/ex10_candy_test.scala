package ko.ch05

import ko.common.{Gen, PropSuite}
import ko.common.Common.genList
import ko.common.Gen.`**`
import TestHelpers.*

class Ex10Test extends PropSuite:
  import Ex10.simulateMachine
  import Input.*

  private val genPosInt: Gen[Int]    = Gen.choose(1, 1000)
  private val genNonNegInt: Gen[Int] = Gen.choose(0, 1000)

  private val genInput: Gen[Input] =
    Gen.boolean.map(b => if b then Coin else Turn)

  private val genInputList: Gen[List[Input]] =
    genList(genInput)

  private val genNoCandiesMachine: Gen[Machine] =
    for
      locked <- Gen.boolean
      coins  <- genNonNegInt
    yield Machine(locked, 0, coins)

  private val genLockedMachine: Gen[Machine] =
    for
      candies <- genPosInt
      coins   <- genNonNegInt
    yield Machine(true, candies, coins)

  private val genUnlockedMachine: Gen[Machine] =
    for
      candies <- genPosInt
      coins   <- genNonNegInt
    yield Machine(false, candies, coins)

  private val genMachine: Gen[Machine] =
    for
      locked  <- Gen.boolean
      candies <- genNonNegInt
      coins   <- genNonNegInt
    yield Machine(locked, candies, coins)

  test("Candy: 캔디 0 개인 기계는 모든 입력을 무시")(genInputList ** genNoCandiesMachine):
    case inputs ** machine =>
      val ((coins, candies), machine1) = simulateMachine(inputs).run(machine)
      assertEquals(candies, 0)
      assertEquals(coins, machine.coins)
      assertEquals(machine1, machine)

  test("Candy: 잠긴 기계에 동전 하나 넣으면 풀림")(genLockedMachine): machine =>
    val ((coins, candies), machine1) = simulateMachine(List(Coin)).run(machine)
    assertEquals(candies, machine.candies)
    assertEquals(coins, machine.coins + 1)
    assertEquals(machine1, Machine(false, candies, coins))

  test("Candy: 잠긴 기계의 손잡이는 무시")(genLockedMachine): machine =>
    val ((coins, candies), machine1) = simulateMachine(List(Turn)).run(machine)
    assertEquals(candies, machine.candies)
    assertEquals(coins, machine.coins)
    assertEquals(machine1, machine)

  test("Candy: 풀린 기계에 동전 추가는 무시")(genUnlockedMachine): machine =>
    val ((coins, candies), machine1) = simulateMachine(List(Coin)).run(machine)
    assertEquals(candies, machine.candies)
    assertEquals(coins, machine.coins)
    assertEquals(machine1, machine)

  test("Candy: 풀린 기계 손잡이 → 캔디 하나 소모 + 재잠금")(genUnlockedMachine): machine =>
    val ((coins, candies), machine1) = simulateMachine(List(Turn)).run(machine)
    assertEquals(candies, machine.candies - 1)
    assertEquals(coins, machine.coins)
    assertEquals(machine1, Machine(true, candies, coins))

  test("Candy: 동전 n 개를 모두 소진하는 시나리오")(genLockedMachine ** genPosInt):
    case machine ** myCoins =>
      val wantToSpendAllMyCoins = (0 until myCoins).flatMap(_ => List(Coin, Turn)).toList
      val ((coins, candies), machine1) = simulateMachine(wantToSpendAllMyCoins).run(machine)
      val spentCoins = math.min(machine.candies, myCoins)

      assertEquals(candies, machine.candies - spentCoins)
      assertEquals(coins, machine.coins + spentCoins)
      assertEquals(machine1, Machine(true, candies, coins))

  test("Candy: 빈 입력은 상태를 바꾸지 않음")(genMachine): machine =>
    val ((coins, candies), machine1) = simulateMachine(List.empty[Input]).run(machine)
    assertEquals(candies, machine.candies)
    assertEquals(coins, machine.coins)
    assertEquals(machine1, machine)
