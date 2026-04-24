package ko.ch12

// ══════════════════════════════════════════════════════════════════
// 12장 공용 타입클래스: Functor / Monad
//
// 책 13장(IO 모나드) 은 11장(Monad) 의 추상을 그대로 전제한다.
// Free[F, A] 는 F 가 어떤 타입 생성자든 Monad 가 되는 "자유 모나드" 이므로,
// 이 Monad trait 을 밑바닥으로 둬야 한다.
//
// 책이 이미 보여 준 부분 — Functor / Monad 의 기본 콤비네이터
// (map, map2, flatMap 추상, as, void, forever, doWhile, replicateM,
// sequence_, foldM, foreachM 등) — 을 그대로 복사해 두었다.
// 이 챕터에서 학습자가 새로 정의해야 하는 것은 Free 의 Monad 인스턴스
// (ex01), runTrampoline (ex02), generic run (ex03), translate/unsafeRunConsole
// (ex04) 이다.
//
// 이름 충돌 주의: ko.ch10 에도 Monad 가 있지만 패키지가 달라 충돌하지 않는다.
// 이 파일은 ko.ch12.Monad. 학습자는 `import ko.ch12.Monad` 로만 쓰면 된다.
// ══════════════════════════════════════════════════════════════════

trait Functor[F[_]]:
  extension [A](fa: F[A])
    def map[B](f: A => B): F[B]

trait Monad[F[_]] extends Functor[F]:
  def unit[A](a: => A): F[A]

  extension [A](fa: F[A])
    def flatMap[B](f: A => F[B]): F[B]

    def map[B](f: A => B): F[B] = flatMap(a => unit(f(a)))

    def map2[B, C](fb: F[B])(f: (A, B) => C): F[C] =
      fa.flatMap(a => fb.map(b => f(a, b)))

    def **[B](fb: F[B]): F[(A, B)] = map2(fb)((_, _))
    def *>[B](fb: F[B]): F[B] = map2(fb)((_, b) => b)

    def as[B](b: B): F[B] = map(_ => b)

    def void: F[Unit] = as(())

    def forever[B]: F[B] =
      lazy val t: F[B] = flatMap(_ => t)
      t

    def doWhile(cond: A => F[Boolean]): F[Unit] = for
      a <- fa
      ok <- cond(a)
      _ <- if ok then doWhile(cond) else unit(())
    yield ()

    def replicateM(n: Int): F[List[A]] =
      LazyList.fill(n)(fa).foldRight(unit(List.empty[A]))(_.map2(_)(_ :: _))

    def replicateM_(n: Int): F[Unit] =
      foreachM(LazyList.fill(n)(fa))(_.void)

  def sequence_[A](fs: LazyList[F[A]]): F[Unit] = foreachM(fs)(_.void)
  def sequence_[A](fs: F[A]*): F[Unit] = sequence_(fs.to(LazyList))

  def when[A](b: Boolean)(fa: => F[A]): F[Boolean] =
    if b then fa.as(true) else unit(false)

  def while_(fa: F[Boolean])(fb: F[Unit]): F[Unit] =
    lazy val t: F[Unit] = while_(fa)(fb)
    fa.flatMap(c => when(c)(t).void)

  def foldM[A, B](l: LazyList[A])(z: B)(f: (B, A) => F[B]): F[B] =
    l match
      case h #:: t => f(z, h).flatMap(z2 => foldM(t)(z2)(f))
      case _       => unit(z)

  def foldM_[A, B](l: LazyList[A])(z: B)(f: (B, A) => F[B]): F[Unit] =
    foldM(l)(z)(f).void

  def foreachM[A](l: LazyList[A])(f: A => F[Unit]): F[Unit] =
    foldM_(l)(())((_, a) => f(a).void)

  def seq[A, B, C](f: A => F[B])(g: B => F[C]): A => F[C] =
    a => f(a).flatMap(g)

object Monad:
  // Function0 Monad — runTrampoline 를 테스트할 때, 그리고 toThunk 인터프리터
  // 에서 쓴다.
  given function0Monad: Monad[Function0] with
    def unit[A](a: => A): Function0[A] = () => a
    extension [A](fa: Function0[A])
      def flatMap[B](f: A => Function0[B]): Function0[B] =
        () => f(fa())()

  // Option Monad — generic `run` (ex03) 가 Monad[F] 위에서 동작함을 보일 때
  // 테스트 타깃으로 쓴다. Par 없이도 충분히 의미 있는 시나리오.
  given optionMonad: Monad[Option] with
    def unit[A](a: => A): Option[A] = Some(a)
    extension [A](fa: Option[A])
      def flatMap[B](f: A => Option[B]): Option[B] = fa.flatMap(f)

  // List Monad — 비결정적 계산 예제.
  given listMonad: Monad[List] with
    def unit[A](a: => A): List[A] = List(a)
    extension [A](fa: List[A])
      def flatMap[B](f: A => List[B]): List[B] = fa.flatMap(f)
