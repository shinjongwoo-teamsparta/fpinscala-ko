package ko.ch11

// ══════════════════════════════════════════════════════════════════
// 11장 (책의 12장) 공용 추상 — Applicative
//
// Applicative 는 Functor 보다 강하고 Monad 보다는 약한 중간 계층.
//
//   unit    : A => F[A]
//   map2    : F[A], F[B], (A, B) => C  => F[C]
//
// 위 두 primitive 만으로도 sequence/traverse/replicateM 같은 수많은
// 유용한 콤비네이터가 나온다. 또 하나의 동치쌍이 있는데:
//
//   apply   : F[A => B], F[A]  => F[B]
//
// `unit + map2` ⇔ `unit + apply` 는 동치다. 책 Exercise 12.2 가 이 동치성
// 을 실제로 두 방향 모두 구현해 보여 달라 요구한다.
//
// 이 파일은 trait `Applicative[F]` 와, 학습자가 문제를 풀 때 반복해서
// 사용할 공용 인스턴스/ADT 들(`optionMonad`, `stateMonad`, `ZipList`,
// `Validated`, `Const`)을 제공한다. 일부 given 은 풀이에 필요한 메서드가
// `???` 이라 학습 초반에는 부분적으로만 동작한다.
//
// 주의 — trait 내부 기본 구현
// ----------------------------
// 책 원본의 exercise 파일을 따라, 이 trait 는 많은 메서드를 `???` 로
// 남긴다. 학습자가 직접 풀 메서드는 각 `exNN_*.scala` 에서 **자유 함수**
// 또는 **object ExNN 의 메서드** 로 새로 정의한다. trait 의 `???` 를
// 수정하는 것이 아니라, 외부에서 같은 시그니처의 학습자 판본을 만들어
// `Applicative[F]` 인스턴스를 인자(혹은 given) 로 받아 구현하는 방식이다.
// 이렇게 하면 한 파일 = 한 문제 구조를 유지하면서도 책의 계층을 공부할
// 수 있다.
// ══════════════════════════════════════════════════════════════════

import java.time.LocalDate

trait Applicative[F[_]] extends Functor[F]:
  self =>

  def unit[A](a: => A): F[A]

  // 책 12.2 — apply/map2 동치성. 둘 중 한쪽을 override 해야 trait 가
  // 실제로 동작한다. Monad 는 `flatMap` 으로 map2 를 override 한다.
  def apply[A, B](fab: F[A => B])(fa: F[A]): F[B] =
    fab.map2(fa)((f, a) => f(a))

  extension [A](fa: F[A])
    def map2[B, C](fb: F[B])(f: (A, B) => C): F[C] =
      apply(apply(unit(f.curried))(fa))(fb)

    def map[B](f: A => B): F[B] =
      apply(unit(f))(fa)

  // 아래 메서드들은 책 exercise. trait 자체는 `???` 로 두고, `exNN_*.scala`
  // 파일이 같은 시그니처로 자유 함수를 정의한다.
  def sequence[A](fas: List[F[A]]): F[List[A]] = ???
  def traverse[A, B](as: List[A])(f: A => F[B]): F[List[B]] = ???
  def replicateM[A](n: Int, fa: F[A]): F[List[A]] = ???

  extension [A](fa: F[A])
    def product[B](fb: F[B]): F[(A, B)] = ???
    def map3[B, C, D](fb: F[B], fc: F[C])(f: (A, B, C) => D): F[D] = ???
    def map4[B, C, D, E](fb: F[B], fc: F[C], fd: F[D])(f: (A, B, C, D) => E): F[E] = ???

  def product[G[_]](G: Applicative[G]): Applicative[[x] =>> (F[x], G[x])] = ???
  def compose[G[_]](G: Applicative[G]): Applicative[[x] =>> F[G[x]]] = ???
  def sequenceMap[K, V](ofa: Map[K, F[V]]): F[Map[K, V]] = ???

object Applicative:
  // ── ZipList ────────────────────────────────────────────────────
  // LazyList 를 "자리 맞춤(zip)" 의미로 Applicative 화. 책 12.4 예시.
  opaque type ZipList[+A] = LazyList[A]

  object ZipList:
    def fromLazyList[A](la: LazyList[A]): ZipList[A] = la
    extension [A](za: ZipList[A]) def toLazyList: LazyList[A] = za

    given zipListApplicative: Applicative[ZipList] with
      def unit[A](a: => A): ZipList[A] = LazyList.continually(a)
      extension [A](fa: ZipList[A])
        override def map2[B, C](fb: ZipList[B])(f: (A, B) => C): ZipList[C] =
          fa.zip(fb).map(f.tupled)

  // ── Validated ──────────────────────────────────────────────────
  // 오류를 누적하는 Either 의 사촌. 12.6 에서 Applicative 인스턴스를 짠다.
  enum Validated[+E, +A]:
    case Valid(get: A) extends Validated[Nothing, A]
    case Invalid(error: E) extends Validated[E, Nothing]

  // ── Const / monoidApplicative ──────────────────────────────────
  // A 를 그대로 들고 있는 파이(Phantom) 펑터. Foldable 의 foldMap 을
  // Traverse.traverse 로 환원할 때 쓰인다.
  type Const[A, B] = A

  given monoidApplicative[M](using m: Monoid[M]): Applicative[[x] =>> Const[M, x]] with
    def unit[A](a: => A): M = m.empty
    override def apply[A, B](m1: M)(m2: M): M = m.combine(m1, m2)

  // ── 주요 Monad given ───────────────────────────────────────────
  // optionMonad 는 기본 Option 을 Monad[Option] 으로. 책 정답에 해당.
  given optionMonad: Monad[Option] with
    def unit[A](a: => A): Option[A] = Some(a)
    extension [A](oa: Option[A])
      override def flatMap[B](f: A => Option[B]): Option[B] = oa.flatMap(f)

  // eitherMonad 는 12.5 에서 학습자가 채운다. trait 인스턴스 자체는
  // 여기에 두되 본체가 `???` 인 스텁만 제공하고, 테스트는
  // `Ex04.eitherMonad[E]` 를 호출해 학습자의 풀이를 검증한다.

  given stateMonad[S]: Monad[[x] =>> State[S, x]] with
    def unit[A](a: => A): State[S, A] = State(s => (a, s))
    extension [A](st: State[S, A])
      override def flatMap[B](f: A => State[S, B]): State[S, B] =
        State.flatMap(st)(f)

  // ── 웹 폼 검증 예제 — 12.6 참고 ─────────────────────────────────
  // Validated 기반 폼 검증 샘플. 학습자가 Ex05 에서 Applicative[Validated]
  // 를 완성하면 아래 `validateWebForm` 이 동작하게 된다. 참고용 예제이므로
  // 테스트 대상은 아니다.
  object WebFormExample:
    import Validated.*
    case class WebForm(name: String, birthdate: LocalDate, phoneNumber: String)

    def validName(name: String): Validated[List[String], String] =
      if name != "" then Valid(name)
      else Invalid(List("Name cannot be empty"))

    def validBirthdate(birthdate: String): Validated[List[String], LocalDate] =
      try Valid(LocalDate.parse(birthdate))
      catch case _: java.time.format.DateTimeParseException =>
        Invalid(List("Birthdate must be in the form yyyy-MM-dd"))

    def validPhone(phoneNumber: String): Validated[List[String], String] =
      if phoneNumber.matches("[0-9]{10}") then Valid(phoneNumber)
      else Invalid(List("Phone number must be 10 digits"))
