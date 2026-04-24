package ko.ch03

// ══════════════════════════════════════════════════════════════════
// Exercise 4.8 — 오류 누적(accumulating) 버전 map2All / traverseAll / sequenceAll
//
// 단락(short-circuit) 하지 않고 발생한 모든 에러를 List[E] 로 모아 준다.
//
// - map2All: 두 Either[List[E], _] 를 합치되, 둘 다 Left 면 에러를 병합.
// - traverseAll: map2All 을 이용해 리스트 순회 중 모든 실패를 누적.
// - sequenceAll: traverseAll(identity).
//
// 시그니처
//   def map2All[E, A, B, C](
//     a: Either[List[E], A],
//     b: Either[List[E], B],
//     f: (A, B) => C
//   ): Either[List[E], C]
//
//   def traverseAll[E, A, B](
//     as: List[A],
//     f: A => Either[List[E], B]
//   ): Either[List[E], List[B]]
//
//   def sequenceAll[E, A](
//     as: List[Either[List[E], A]]
//   ): Either[List[E], List[A]]
// ══════════════════════════════════════════════════════════════════

object Ex08:
  def map2All[E, A, B, C](
    a: Either[List[E], A],
    b: Either[List[E], B],
    f: (A, B) => C
  ): Either[List[E], C] = ???

  def traverseAll[E, A, B](
    as: List[A],
    f: A => Either[List[E], B]
  ): Either[List[E], List[B]] = ???

  def sequenceAll[E, A](
    as: List[Either[List[E], A]]
  ): Either[List[E], List[A]] = ???
