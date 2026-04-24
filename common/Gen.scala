package ko.common

import annotation.targetName
import scala.util.control.NonFatal
import ko.common.Gen.*
import ko.common.Prop.*
import ko.common.Prop.Status.*
import ko.common.Prop.Result.*

// ──────────────────────────────────────────────────────────────────
// Gen / Prop / SGen — 『Functional Programming in Scala』 Chapter 8
// answers/testing/Exhaustive.scala에서 Par·Cogen·예제 Prop 제거한 최소 이식.
// 속성 기반 테스트(Property-based testing)에 exhaustive 도메인 검사까지 결합한 버전.
// ──────────────────────────────────────────────────────────────────

opaque type Prop = (MaxSize, TestCases, RNG) => Result

object Prop:

  opaque type TestCases = Int
  object TestCases:
    extension (x: TestCases) def toInt: Int = x
    def fromInt(x: Int): TestCases = x

  opaque type MaxSize = Int
  object MaxSize:
    extension (x: MaxSize) def toInt: Int = x
    def fromInt(x: Int): MaxSize = x

  opaque type FailedCase = String
  object FailedCase:
    extension (f: FailedCase) def string: String = f
    def fromString(s: String): FailedCase = s

  enum Status:
    case Proven, Unfalsified

  enum Result:
    case Falsified(failure: FailedCase)
    case Passed(status: Status, testCases: TestCases)

  extension (self: Prop)
    def &&(that: Prop): Prop =
      (max, n, rng) => self.tag("and-left")(max, n, rng) match
        case Passed(a, n) => that.tag("and-right")(max, n, rng) match
          case Passed(s, m) => Passed(s, TestCases.fromInt(n.toInt + m.toInt))
          case x => x
        case x => x

    def ||(that: Prop): Prop =
      (max, n, rng) => self.tag("or-left")(max, n, rng) match
        case Falsified(msg) => that.tag("or-right").tag(msg.string)(max, n, rng)
        case x => x

    def tag(msg: String): Prop =
      (max, n, rng) => self(max, n, rng) match
        case Falsified(e) => Falsified(FailedCase.fromString(s"$msg($e)"))
        case x => x

    def check(
      maxSize: MaxSize = 100,
      testCases: TestCases = 100,
      rng: RNG = RNG.Simple(System.currentTimeMillis)
    ): Result =
      self(maxSize, testCases, rng)

  def forAll[A](a: Gen[A])(f: A => Boolean): Prop =
    (max, n, rng) =>
      def go(i: Int, j: Int, l: LazyList[Option[A]], onEnd: Int => Result): Result =
        if i == j then Passed(Unfalsified, i)
        else l match
          case Some(h) #:: t =>
            try
              if f(h) then go(i + 1, j, t, onEnd)
              else Falsified(h.toString)
            catch
              case NonFatal(e) => Falsified(buildMsg(h, e))
          case None #:: _ => Passed(Unfalsified, i)
          case _ => onEnd(i)
      val numFromExhaustiveList = TestCases.fromInt(n.toInt / 3)
      go(0, numFromExhaustiveList, a.exhaustive, i => Passed(Proven, i)) match
        case Passed(Unfalsified, _) =>
          val rands = randomLazyList(a)(rng).map(Some(_))
          go(numFromExhaustiveList, n, rands, i => Passed(Unfalsified, i))
        case s => s

  def buildMsg[A](s: A, e: Throwable): String =
    // 예외 스택을 사용자/공통 코드(ko.*) 프레임 위주로만 표시.
    // 없으면 앞쪽 8개만. munit 쪽 필터가 적용되지 않는 경로라 여기서 줄인다.
    val all = e.getStackTrace
    val user = all.filter(_.getClassName.startsWith("ko."))
    val shown = if user.nonEmpty then user else all.take(8)
    val hidden = all.length - shown.length
    val trace = shown.mkString("  ", "\n  ", "")
    val suffix = if hidden > 0 then s"\n  ... $hidden more" else ""
    s"test case: $s\n" +
      s"generated an exception: ${e.getClass.getSimpleName}: ${e.getMessage}\n" +
      s"stack trace:\n$trace$suffix"

  def apply(f: (TestCases, RNG) => Result): Prop =
    (_, n, rng) => f(n, rng)

  @targetName("forAllSized")
  def forAll[A](g: SGen[A])(f: A => Boolean): Prop = g match
    case SGen.Unsized(g2) => forAll(g2)(f)
    case SGen.Sized(gs) => forAll(gs)(f)

  def forAll[A](g: Int => Gen[A])(f: A => Boolean): Prop =
    (max, n, rng) =>
      val casesPerSize = TestCases.fromInt(n.toInt / max + 1)
      val props: List[Prop] =
        LazyList.from(0).take(max.toInt + 1).map(i => forAll(g(i))(f)).toList
      val p: Prop = props.map[Prop](p => (max, n, rng) => p(max, casesPerSize, rng))
        .reduceLeft(_ && _)
      p(max, n, rng) match
        case Passed(Proven, n) => Passed(Unfalsified, n)
        case x => x

  def verify(p: => Boolean): Prop =
    (_, _, _) => Passed(Proven, 1)

case class Gen[+A](sample: State[RNG, A], exhaustive: LazyList[Option[A]]):
  def map[B](f: A => B): Gen[B] =
    Gen(sample.map(f), exhaustive.map(_.map(f)))

  def map2[B, C](g: Gen[B])(f: (A, B) => C): Gen[C] =
    Gen(sample.map2(g.sample)(f),
      map2LazyList(exhaustive, g.exhaustive)(map2Option(_, _)(f)))

  def flatMap[B](f: A => Gen[B]): Gen[B] =
    Gen(sample.flatMap(a => f(a).sample),
      exhaustive.flatMap:
        case None => unbounded
        case Some(a) => f(a).exhaustive
    )

  def listOfN(size: Int): Gen[List[A]] =
    Gen.listOfN(size, this)

  def listOfN(size: Gen[Int]): Gen[List[A]] =
    size.flatMap(n => this.listOfN(n))

  def list: SGen[List[A]] = SGen.Sized(n => listOfN(n))
  def nonEmptyList: SGen[List[A]] = SGen.Sized(n => listOfN(n.max(1)))

  def unsized: SGen[A] = SGen.Unsized(this)

  def **[B](g: Gen[B]): Gen[(A, B)] =
    map2(g)((_, _))

object Gen:
  type Domain[+A] = LazyList[Option[A]]

  def bounded[A](a: LazyList[A]): Domain[A] = a.map(Some(_))
  def unbounded: Domain[Nothing] = LazyList(None)

  def unit[A](a: => A): Gen[A] =
    Gen(State.unit(a), bounded(LazyList(a)))

  def boolean: Gen[Boolean] =
    Gen(State(RNG.boolean), bounded(LazyList(true, false)))

  def choose(start: Int, stopExclusive: Int): Gen[Int] =
    Gen(State(RNG.nonNegativeInt).map(n => start + n % (stopExclusive - start)),
      bounded(LazyList.from(start).take(stopExclusive - start)))

  def listOfN[A](n: Int, g: Gen[A]): Gen[List[A]] =
    Gen(State.sequence(List.fill(n)(g.sample)),
      cartesian(LazyList.continually(g.exhaustive).take(n))
        .map(l => sequenceOption(l.toList)))

  def cartesian[A](s: LazyList[LazyList[A]]): LazyList[LazyList[A]] =
    s.foldRight(LazyList(LazyList[A]()))((hs, ts) => map2LazyList(hs, ts)(LazyList.cons(_, _)))

  def map2Option[A, B, C](oa: Option[A], ob: Option[B])(f: (A, B) => C): Option[C] =
    for
      a <- oa
      b <- ob
    yield f(a, b)

  def map2LazyList[A, B, C](sa: LazyList[A], sb: => LazyList[B])(f: (A, => B) => C): LazyList[C] =
    for
      a <- sa
      b <- sb
    yield f(a, b)

  def sequenceOption[A](o: List[Option[A]]): Option[List[A]] =
    o.foldLeft[Option[List[A]]](Some(List()))(
      (t, h) => map2Option(h, t)(_ :: _)).map(_.reverse)

  def double: Gen[Double] = Gen(State(RNG.double), unbounded)
  def int: Gen[Int] = Gen(State(RNG.int), unbounded)

  def choose(i: Double, j: Double): Gen[Double] =
    Gen(State(RNG.double).map(d => i + d * (j - i)), unbounded)

  def union[A](g1: Gen[A], g2: Gen[A]): Gen[A] =
    Gen(
      State(RNG.boolean).flatMap(b => if b then g1.sample else g2.sample),
      interleave(g1.exhaustive, g2.exhaustive)
    )

  def interleave[A](s1: LazyList[A], s2: LazyList[A]): LazyList[A] =
    s1.map(Some(_)).zipAll(s2.map(Some(_)), None, None).flatMap((a, a2) => LazyList((a.toList ++ a2.toList)*))

  def weighted[A](g1: (Gen[A], Double), g2: (Gen[A], Double)): Gen[A] =
    val g1Threshold = g1._2.abs / (g1._2.abs + g2._2.abs)
    def bools: LazyList[Boolean] =
      randomLazyList(double.map(_ < g1Threshold))(RNG.Simple(302837L))
    Gen(State(RNG.double).flatMap(d => if d < g1Threshold then g1._1.sample else g2._1.sample),
      interleave(bools, g1._1.exhaustive, g2._1.exhaustive))

  def randomLazyList[A](g: Gen[A])(rng: RNG): LazyList[A] =
    LazyList.unfold(rng)(rng => Some(g.sample.run(rng)))

  def interleave[A](b: LazyList[Boolean], s1: LazyList[A], s2: LazyList[A]): LazyList[A] =
    b.headOption.map: hd =>
      if hd then s1 match
        case h #:: t => LazyList.cons(h, interleave(b drop 1, t, s2))
        case _ => s2
      else s2 match
        case h #:: t => LazyList.cons(h, interleave(b drop 1, s1, t))
        case _ => s1
    .getOrElse(LazyList.empty)

  def stringN(n: Int): Gen[String] =
    listOfN(n, choose(0, 127)).map(_.map(_.toChar).mkString)

  def string: SGen[String] = SGen.Sized(stringN)

  val smallInt = Gen.choose(-10, 10)

  object `**`:
    def unapply[A, B](p: (A, B)) = Some(p)

end Gen

enum SGen[+A]:
  case Sized(forSize: Int => Gen[A])
  case Unsized(get: Gen[A])

  def map[B](f: A => B): SGen[B] = this match
    case Sized(g) => Sized(g.andThen(_.map(f)))
    case Unsized(g) => Unsized(g.map(f))

  def flatMap[B](f: A => Gen[B]): SGen[B] = this match
    case Sized(g) => Sized(g.andThen(_.flatMap(f)))
    case Unsized(g) => Unsized(g.flatMap(f))

  def **[B](s2: SGen[B]): SGen[(A, B)] = (this, s2) match
    case (Sized(g), Sized(g2)) => Sized(n => g(n) ** g2(n))
    case (Unsized(g), Unsized(g2)) => Unsized(g ** g2)
    case (Sized(g), Unsized(g2)) => Sized(n => g(n) ** g2)
    case (Unsized(g), Sized(g2)) => Sized(n => g ** g2(n))
