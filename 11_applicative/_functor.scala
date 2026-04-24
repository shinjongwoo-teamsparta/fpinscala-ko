package ko.ch11

// ══════════════════════════════════════════════════════════════════
// 11장 (책의 12장) 공용 추상 — Functor
//
// 책 10장(Monoid) → 11장(Monad) → 12장(Applicative & Traverse) 로 쌓이는
// 계층에서 최하단. `Applicative[F]` 가 이 Functor 를 상속한다.
//
//   trait Functor[F[_]]  (이 파일)
//       ↑
//   trait Applicative[F[_]] extends Functor[F]
//       ↑
//   trait Monad[F[_]]       extends Applicative[F]
//
//   trait Traverse[F[_]]    extends Functor[F], Foldable[F]
//
// 주의 — 이름 충돌
// ---------------
// 표준 라이브러리나 cats 의 Functor 와는 무관한 이 챕터 전용 학습용
// 정의다. 다른 챕터 ADT 에 의존하지 않는다.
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
