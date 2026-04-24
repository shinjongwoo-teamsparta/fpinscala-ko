package ko.ch03

// ══════════════════════════════════════════════════════════════════
// Exercise 4.7 — Either.traverse / Either.sequence
//
// Option 에서와 같은 형태. 하나라도 Left 면 즉시 그 Left 를 돌려
// 주는 "첫 에러 단락" 의미를 갖는다.
//
// 힌트
// - traverse 는 map2 또는 foldRight + map2 로.
// - sequence 는 traverse(es)(identity) 한 줄로 충분.
//
// 시그니처
//   def traverse[E, A, B](es: List[A])(f: A => Either[E, B]): Either[E, List[B]]
//   def sequence[E, A](es: List[Either[E, A]]): Either[E, List[A]]
// ══════════════════════════════════════════════════════════════════

object Ex07:
  def traverse[E, A, B](es: List[A])(f: A => Either[E, B]): Either[E, List[B]] = ???

  def sequence[E, A](es: List[Either[E, A]]): Either[E, List[A]] = ???
