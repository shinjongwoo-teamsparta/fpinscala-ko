package ko.ch12

import ko.common.{Gen, PropSuite}
import TestHelpers.*

class Ex04Test extends PropSuite:

  // ── translate ────────────────────────────────────────────────────
  //
  // Option → List 같은 단순 자연변환으로 translate 만 타입-변환이 잘
  // 되는지 확인한다. 해석은 ex03 의 `run` 을 거쳐 본다.

  test("Ex04.translate — Option → List 로 번역 후 run[List]")(genInt): a =>
    val fa: Free[Option, Int] = Free.Suspend(Some(a))
    val fb: Free[List, Int] = Ex04.translate(fa)([x] => (o: Option[x]) => o.toList)
    assertEquals(Ex03.run(fb), List(a))

  test("Ex04.translate — Option None → List.empty 로 번역되면 run 은 Nil")(Gen.unit(())): _ =>
    val fa: Free[Option, Int] =
      Free.Suspend(Option.empty[Int]).flatMap(x => Free.Return(x + 1))
    val fb: Free[List, Int] = Ex04.translate(fa)([x] => (o: Option[x]) => o.toList)
    assertEquals(Ex03.run(fb), List.empty[Int])

  test("Ex04.translate — 항등 자연변환이면 run 결과가 동일")(genInt): a =>
    val fa: Free[Option, Int] =
      Free.Suspend(Some(a)).flatMap(x => Free.Suspend(Some(x * 3)))
    val fb: Free[Option, Int] = Ex04.translate(fa)([x] => (o: Option[x]) => o)
    assertEquals(Ex03.run(fb), Ex03.run(fa))

  // ── unsafeRunConsole ────────────────────────────────────────────
  //
  // stdin 에 의존하지 않고 확인하려면 Console.toThunk 대신 직접 System.in
  // 을 막아야 해 가독성이 떨어진다. 여기서는 "PrintLine 만 연속한 스크립트"
  // 가 올바르게 실행되는지 확인한다 — println 이 System.out 에 쓰이므로,
  // Console.setOut 으로 잡아낸다.

  test("Ex04.unsafeRunConsole — PrintLine 스크립트가 순서대로 실행")(Gen.unit(())): _ =>
    import java.io.{ByteArrayOutputStream, PrintStream}
    val prog: Free[Console, Unit] =
      Console.printLn("hello").flatMap(_ => Console.printLn("world"))
    val baos = new ByteArrayOutputStream
    // scala 표준 println 은 scala.Console.out 을 본다. System.setOut 만으론
    // 안 잡히니 Console.withOut 을 함께 쓴다.
    scala.Console.withOut(new PrintStream(baos)):
      Ex04.unsafeRunConsole(prog)
    val lines = baos.toString.linesIterator.toList
    assertEquals(lines, List("hello", "world"))

  test("Ex04.unsafeRunConsole — 깊게 중첩된 PrintLine 도 스택-세이프")(Gen.unit(())): _ =>
    import java.io.{ByteArrayOutputStream, PrintStream}
    val depth = 10000
    val prog: Free[Console, Unit] =
      (0 until depth).foldLeft[Free[Console, Unit]](Free.Return(()))((acc, _) =>
        acc.flatMap(_ => Console.printLn("x"))
      )
    val baos = new ByteArrayOutputStream
    scala.Console.withOut(new PrintStream(baos)):
      Ex04.unsafeRunConsole(prog)
    // depth 만큼의 "x" 라인이 쌓여 있어야 한다.
    val n = baos.toString.linesIterator.size
    assertEquals(n, depth)
