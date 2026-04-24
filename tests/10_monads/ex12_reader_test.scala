package ko.ch10

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex12Test extends PropSuite:

  test("Ex12.readerMonad[Int] — unit 은 환경 무시")(genInt ** genInt):
    case n ** r =>
      val m = Reader.readerMonad[Int]
      assertEquals(m.unit(n).run(r), n)

  test("Ex12.readerMonad[Int] — flatMap 은 같은 r 을 양쪽에 공급")(genInt): r =>
    val m = Reader.readerMonad[Int]
    import m.*
    val fa: Reader[Int, Int] = Reader.ask[Int]
    val f: Int => Reader[Int, (Int, Int)] = a => Reader(env => (a, env))
    assertEquals(fa.flatMap(f).run(r), (r, r))

  test("Ex12.readerMonad[Int] — map")(genInt): r =>
    val m = Reader.readerMonad[Int]
    import m.*
    val fa: Reader[Int, Int] = Reader.ask[Int]
    assertEquals(fa.map(_ + 1).run(r), r + 1)

  test("Ex12.readerMonad[Int] — 결합 법칙")(genInt): r =>
    val m = Reader.readerMonad[Int]
    import m.*
    val fa: Reader[Int, Int] = Reader.ask[Int]
    val f: Int => Reader[Int, Int]    = i => Reader(_ => i + 1)
    val g: Int => Reader[Int, String] = i => Reader(env => s"$i@$env")
    assertEquals(
      fa.flatMap(f).flatMap(g).run(r),
      fa.flatMap(a => f(a).flatMap(g)).run(r)
    )

  test("Ex12.readerMonad[Int] — 항등 법칙 (좌/우)")(genInt ** genInt):
    case n ** r =>
      val m = Reader.readerMonad[Int]
      import m.*
      val f: Int => Reader[Int, String] = i => Reader(env => s"$i-$env")
      // 좌항등: unit(n).flatMap(f) == f(n)
      assertEquals(m.unit(n).flatMap(f).run(r), f(n).run(r))
      // 우항등: fa.flatMap(unit) == fa
      val fa: Reader[Int, Int] = Reader.ask[Int]
      assertEquals(fa.flatMap(m.unit(_)).run(r), fa.run(r))
