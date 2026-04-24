package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.3 — 자기사상(endomorphism) monoid
//
// 타입 A => A 인 함수들은 "합성" 연산 아래에서 monoid 를 이룬다.
// 항등원은 identity 함수.
//
// 구현시 선택지가 하나 있다: combine 을 f compose g 로 할 것인가,
// f andThen g 로 할 것인가? 둘 다 monoid 법칙은 만족한다. 이 챕터 뒷부분
// 에서 foldRight/foldLeft 를 endoMonoid 로 유도할 때 한쪽 방향이 더
// 자연스러워지는데, 해당 exercise 에서 맞춰 쓰면 된다.
//
// 시그니처
//   def endoMonoid[A]: Monoid[A => A]
// ══════════════════════════════════════════════════════════════════

object Ex03:
  def endoMonoid[A]: Monoid[A => A] = ???
