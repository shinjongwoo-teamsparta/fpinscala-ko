package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.13 (5/5) — LazyList.zipAll
//
// 두 LazyList 를 끝까지 맞붙여 (Option[A], Option[B]) 쌍으로 반환.
// 한쪽이 소진된 뒤에도 다른 쪽이 남아 있으면 그 쪽은 None 으로 채우며
// 계속 이어 간다. 양쪽이 모두 Empty 가 되면 종료.
//
// 5.11 의 unfold 로 구현. startsWith 을 깔끔히 표현할 때 기반이 된다.
//
// 시그니처
//   def zipAll[B](that: LazyList[B]): LazyList[(Option[A], Option[B])]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def zipAll[B](that: LazyList[B]): LazyList[(Option[A], Option[B])] = ???
