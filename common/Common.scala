package ko.common

import java.util.concurrent.{ExecutorService, Executors}

// ──────────────────────────────────────────────────────────────────
// Common — 여러 chapter exercise 에서 공통으로 쓰이는 Gen·상수·유틸.
// 원본 fpinscala.exercises.common.Common 를 ko.common 에 이식.
// 챕터 전용 Gen·변환기는 여기가 아니라 tests/NN_chapter/_helpers.scala 에.
// ──────────────────────────────────────────────────────────────────

object Common:
  // Par/Prop 병렬 테스트에서 쓰는 공용 executor.
  lazy val service: ExecutorService = Executors.newFixedThreadPool(4)

  // 피보나치 수열 선행 21 항 (01 장의 fib 검증용).
  lazy val theFirst21FibonacciNumbers: IndexedSeq[Int] =
    IndexedSeq(0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765)

  lazy val genLengthOfFibonacciSeq: Gen[Int] =
    Gen.choose(0, theFirst21FibonacciNumbers.length)

  // 짧은 컬렉션 생성에 쓰는 기준 길이.
  lazy val genShortNumber: Gen[Int] = Gen.choose(0, 20)

  // 영문 소문자 문자/문자열.
  lazy val genChar: Gen[Char] = Gen.choose(97, 123).map(_.toChar)
  lazy val genString: Gen[String] = genList(genChar).map(_.mkString)

  // ko.common.RNG 기반 Gen. 학습자 챕터(ko.chNN)에서 자체 RNG 를 만드는
  // 경우에는 각 챕터의 helpers 가 자체 genRNG 를 두면 된다.
  lazy val genRNG: Gen[RNG] = Gen.int.map(i => RNG.Simple(i.toLong))

  // scala.collection.List 기반 Gen. 각 챕터가 자체 ADT(ko.chNN.List 등)
  // 로 변환해 쓰려면 helpers 에서 .map(converter) 를 건다.
  lazy val genIntList: Gen[List[Int]] = genList(Gen.int)
  lazy val genDoubleList: Gen[List[Double]] = genList(Gen.double)
  lazy val genStringList: Gen[List[String]] = genList(genString)
  lazy val genBooleanList: Gen[List[Boolean]] = genList(Gen.boolean)

  lazy val genIntOption: Gen[Option[Int]] =
    Gen.int.map(i => if i % 2 == 0 then Some(i / 2) else None)

  lazy val genIntIndexedSeq: Gen[IndexedSeq[Int]] = genList(Gen.int).map(_.toIndexedSeq)
  lazy val genDoubleIndexedSeq: Gen[IndexedSeq[Double]] = genList(Gen.double).map(_.toIndexedSeq)
  lazy val genStringIndexedSeq: Gen[IndexedSeq[String]] = genList(genString).map(_.toIndexedSeq)
  lazy val genBooleanIndexedSeq: Gen[IndexedSeq[Boolean]] = genList(Gen.boolean).map(_.toIndexedSeq)

  lazy val genIntLazyList: Gen[LazyList[Int]] = genLazyList(Gen.int)
  lazy val genDoubleLazyList: Gen[LazyList[Double]] = genLazyList(Gen.double)
  lazy val genStringLazyList: Gen[LazyList[String]] = genLazyList(genString)
  lazy val genBooleanLazyList: Gen[LazyList[Boolean]] = genLazyList(Gen.boolean)

  def genList[A](g: Gen[A]): Gen[List[A]] =
    for
      n <- genShortNumber
      xs <- Gen.listOfN(n, g)
    yield xs

  def genNonEmptyList[A](g: Gen[A]): Gen[List[A]] =
    for
      n <- Gen.choose(1, 20)
      xs <- Gen.listOfN(n, g)
    yield xs

  def genLazyList[A](g: Gen[A]): Gen[LazyList[A]] =
    def loop(): Gen[LazyList[A]] =
      Gen.boolean.flatMap: stop =>
        if stop then Gen.unit(LazyList.empty)
        else
          for
            h <- g
            t <- loop()
          yield LazyList.cons(h, t)
    loop()
