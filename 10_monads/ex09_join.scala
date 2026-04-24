package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.12 — join
//
// "한 겹 벗겨내기". F[F[A]] 를 F[A] 로 납작하게 만든다.
//
//   Option[Option[A]]    ⇒  flatten
//   List[List[A]]        ⇒  concat
//
// flatMap 을 이미 안다면 `flatMap(identity)` 로 끝.
//
// ⚠ 이 파일은 trait Monad 의 `join` extension 이 위임하는 실구현 자리.
// 호출 경로: `ffa.join` → `Ex09.join(this)(ffa)`.
//
// 시그니처
//   def join[F[_], A](m: Monad[F])(ffa: F[F[A]]): F[A]
// ══════════════════════════════════════════════════════════════════

object Ex09:
  def join[F[_], A](m: Monad[F])(ffa: F[F[A]]): F[A] =
    ???
