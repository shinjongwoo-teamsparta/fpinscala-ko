package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.5 — Monad[Either[E, _]]
//
// Left 가 하나라도 나오면 결과가 Left, 그렇지 않으면 Right. 책 11장
// 에서 이미 익숙한 모양이지만 `Monad` trait 인스턴스로 다시 짠다.
//
//   def eitherMonad[E]: Monad[Either[E, _]]
//
// 단순히 `unit = Right`, `flatMap` 은 Left 전파 + Right 면 함수 적용.
//
// 참고 — Either 의 Monad 는 오류를 "누적" 하지 않는다. 오류 누적은 12.6
// 의 Validated 에서 본다.
// ══════════════════════════════════════════════════════════════════

object Ex04:

  def eitherMonad[E]: Monad[[x] =>> Either[E, x]] = ???
