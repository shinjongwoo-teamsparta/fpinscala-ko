package ko.ch10

// ══════════════════════════════════════════════════════════════════
// 10장 공용 타입클래스: Functor / Monad
//
// 책(『FP in Scala, 2e』) 11장의 Monad 추상화를 그대로 옮겼다. 책에서
// 이미 예제로 주어진 코드 — Functor 전체, Monad 의 unit(추상) /
// flatMap / map / map2 기본 구현 — 는 이 파일에 그대로 둔다. 학습자가
// 풀어야 할 stub 메서드들 (sequence, traverse, replicateM, filterM,
// compose, flatMapViaCompose, join, flatMapViaJoinAndMap,
// composeViaJoinAndMap) 은 각 `exNN_*.scala` 파일의 `object ExNN` 으로
// 분리해 두고, 이 trait 의 본문은 그 object 호출로 전달한다.
//
// 이렇게 하면
//   - `monad.sequence(...)` 같은 호출부는 책과 동일하게 유지
//   - 한 exercise = 한 파일 = 한 구현체 규약을 보존
// 둘을 동시에 만족시킬 수 있다.
//
// 참고: trait 안에서 선언한 `extension` 블록은 "이 trait 의 given 이
// 스코프에 있을 때" 만 해제된다. 따라서 구체 instance 를 `summon` 하거나
// `import tm.given` / `import tm.*` 형태로 쓰는 것이 중요하다.
// ══════════════════════════════════════════════════════════════════

trait Functor[F[_]]:
  extension [A](fa: F[A])
    def map[B](f: A => B): F[B]

  extension [A, B](fab: F[(A, B)])
    def distribute: (F[A], F[B]) =
      (fab.map(_(0)), fab.map(_(1)))

  extension [A, B](e: Either[F[A], F[B]])
    def codistribute: F[Either[A, B]] =
      e match
        case Left(fa)  => fa.map(Left(_))
        case Right(fb) => fb.map(Right(_))

object Functor:
  given listFunctor: Functor[List] with
    extension [A](as: List[A])
      def map[B](f: A => B): List[B] = as.map(f)

// ──────────────────────────────────────────────────────────────────
// Monad 추상화.
//
// 책이 이미 채워준 것
//   def unit[A](a: => A): F[A]               ← 추상. 각 instance 가 구현.
//   extension[A](fa) def flatMap(f)           ← 기본: fa.map(f).join
//   extension[A](fa) def map(f)               ← 기본: fa.flatMap(a => unit(f(a)))
//   extension[A](fa) def map2(fb)(f)          ← 기본: flatMap/map 로 구성
//
// 학습자가 채울 것 (각 exercise 파일에 분리)
//   sequence, traverse                ← ex04
//   replicateM                        ← ex05
//   filterM                           ← ex06
//   compose                           ← ex07
//   flatMapViaCompose                 ← ex08
//   join                              ← ex09
//   flatMapViaJoinAndMap,
//   composeViaJoinAndMap              ← ex10
// ──────────────────────────────────────────────────────────────────
trait Monad[F[_]] extends Functor[F]:
  def unit[A](a: => A): F[A]

  extension [A](fa: F[A])
    def flatMap[B](f: A => F[B]): F[B] =
      fa.map(f).join

    def map[B](f: A => B): F[B] =
      fa.flatMap(a => unit(f(a)))

    def map2[B, C](fb: F[B])(f: (A, B) => C): F[C] =
      fa.flatMap(a => fb.map(b => f(a, b)))

  // --- ex04 ---
  def sequence[A](fas: List[F[A]]): F[List[A]] =
    Ex04.sequence(this)(fas)

  def traverse[A, B](as: List[A])(f: A => F[B]): F[List[B]] =
    Ex04.traverse(this)(as)(f)

  // --- ex05 ---
  def replicateM[A](n: Int, fa: F[A]): F[List[A]] =
    Ex05.replicateM(this)(n, fa)

  // --- ex06 ---
  def filterM[A](as: List[A])(f: A => F[Boolean]): F[List[A]] =
    Ex06.filterM(this)(as)(f)

  // --- ex07 ---
  def compose[A, B, C](f: A => F[B], g: B => F[C]): A => F[C] =
    Ex07.compose(this)(f, g)

  // --- ex08 ---
  extension [A](fa: F[A])
    def flatMapViaCompose[B](f: A => F[B]): F[B] =
      Ex08.flatMapViaCompose(this)(fa)(f)

  // --- ex09 ---
  extension [A](ffa: F[F[A]])
    def join: F[A] =
      Ex09.join(this)(ffa)

  // --- ex10 ---
  extension [A](fa: F[A])
    def flatMapViaJoinAndMap[B](f: A => F[B]): F[B] =
      Ex10.flatMapViaJoinAndMap(this)(fa)(f)

  def composeViaJoinAndMap[A, B, C](f: A => F[B], g: B => F[C]): A => F[C] =
    Ex10.composeViaJoinAndMap(this)(f, g)

end Monad

object Monad
