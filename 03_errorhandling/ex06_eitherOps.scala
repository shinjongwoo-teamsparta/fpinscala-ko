package ko.ch03

// ══════════════════════════════════════════════════════════════════
// Exercise 4.6 — map / flatMap / orElse / map2 (Either)
//
// Option 의 네 combinator 를 Either 로 일반화한다. 성공(Right) 은
// 전파하고, 실패(Left) 는 첫 번째 것을 단락(short-circuit) 방식으로
// 고정한다.
//
// `_either.scala` 의 Either enum 이 이 Ex06 로 위임하므로 테스트는
// `e.map(f)`, `e.flatMap(g)`, `e.orElse(alt)`, `a.map2(b)(f)` 형태로
// 호출된다.
//
// 유의
// - flatMap / orElse / map2 는 결과 타입의 오류 쪽을 더 넓게 허용하기
//   위해 `EE >: E` 를 둔다.
// - map2 는 for-comprehension (flatMap + map) 로도 간결히 표현 가능.
//
// 시그니처
//   def map[E, A, B](e: Either[E, A], f: A => B): Either[E, B]
//   def flatMap[E, EE >: E, A, B](e: Either[E, A], f: A => Either[EE, B]): Either[EE, B]
//   def orElse[E, EE >: E, A, B >: A](e: Either[E, A], b: => Either[EE, B]): Either[EE, B]
//   def map2[E, EE >: E, A, B, C](e: Either[E, A], b: Either[EE, B])(f: (A, B) => C): Either[EE, C]
// ══════════════════════════════════════════════════════════════════

object Ex06:
  def map[E, A, B](e: Either[E, A], f: A => B): Either[E, B] = ???

  def flatMap[E, EE >: E, A, B](e: Either[E, A], f: A => Either[EE, B]): Either[EE, B] = ???

  def orElse[E, EE >: E, A, B >: A](e: Either[E, A], b: => Either[EE, B]): Either[EE, B] = ???

  def map2[E, EE >: E, A, B, C](e: Either[E, A], b: Either[EE, B])(f: (A, B) => C): Either[EE, C] = ???
