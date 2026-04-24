package ko.ch10

import ko.common.Gen
import ko.common.Common as C

// ══════════════════════════════════════════════════════════════════
// 10장 테스트 헬퍼
//
// Monad[F[_]] 를 그대로 검증하려면 임의의 F 에 대한 "값 비교" 수단이
// 필요하다. F = Option / List / LazyList / Id 는 값 동치가 바로 되지만,
// Reader[Unit, _] 는 `run(())` 으로 실행해 줘야 한다. 이런 "F 를 어떻게
// 실행/비교할 것인가" 를 추상화한 것이 `TestedMonad` 이다.
//
// 각 테스트는 F 를 하나 고정하고 TestedMonad[F] 를 스코프에 가져와
// 법칙/구현을 확인하는 식으로 작성한다.
// ══════════════════════════════════════════════════════════════════

object TestHelpers:

  // ── Monad instance 를 "실행 가능한 껍질" 로 감싸 주는 trait.
  trait TestedMonad[F[_]]:
    val monad: Monad[F]
    /** 비교용으로 쓰이는 canonical embedding. 구현체마다 다르다. */
    def pure[A]: A => F[A]
    /** 두 F[A] 가 "의미적으로 같음" 을 munit 으로 검증. */
    def assertFs[A](actual: F[A], expected: F[A]): Unit

  // ── Option ─────────────────────────────────────────────────────
  def optionTM: TestedMonad[Option] = new:
    val monad: Monad[Option] = Ex01.optionMonad
    def pure[A]: A => Option[A] = Some.apply
    def assertFs[A](actual: Option[A], expected: Option[A]): Unit =
      munit.Assertions.assertEquals(actual, expected)

  // ── LazyList ───────────────────────────────────────────────────
  def lazyListTM: TestedMonad[LazyList] = new:
    val monad: Monad[LazyList] = Ex02.lazyListMonad
    def pure[A]: A => LazyList[A] = a => LazyList(a)
    def assertFs[A](actual: LazyList[A], expected: LazyList[A]): Unit =
      // LazyList 는 force 후 비교해야 equals 가 의미 있다.
      munit.Assertions.assertEquals(actual.toList, expected.toList)

  // ── List ───────────────────────────────────────────────────────
  def listTM: TestedMonad[List] = new:
    val monad: Monad[List] = Ex03.listMonad
    def pure[A]: A => List[A] = a => List(a)
    def assertFs[A](actual: List[A], expected: List[A]): Unit =
      munit.Assertions.assertEquals(actual, expected)

  // ── Id ─────────────────────────────────────────────────────────
  def idTM: TestedMonad[Id] = new:
    val monad: Monad[Id] = Id.idMonad
    def pure[A]: A => Id[A] = a => Id(a)
    def assertFs[A](actual: Id[A], expected: Id[A]): Unit =
      munit.Assertions.assertEquals(actual, expected)

  // ── Reader[Unit, _] ────────────────────────────────────────────
  // Reader 는 type lambda 로 F 를 만들어 Monad[F] 에 맞춘다. 비교할 때
  // `run(())` 으로 실행해 일반 값으로 환원한다.
  type ReaderU[A] = Reader[Unit, A]
  def readerTM: TestedMonad[ReaderU] = new:
    val monad: Monad[ReaderU] = Reader.readerMonad[Unit]
    def pure[A]: A => ReaderU[A] = monad.unit(_)
    def assertFs[A](actual: ReaderU[A], expected: ReaderU[A]): Unit =
      munit.Assertions.assertEquals(actual.run(()), expected.run(()))

  // ── Gen 들 ─────────────────────────────────────────────────────
  val genInt: Gen[Int] = Gen.int
  val genString: Gen[String] = C.genString
  val genIntList: Gen[List[Int]] = C.genIntList
  val genSmallN: Gen[Int] = Gen.choose(0, 6)
