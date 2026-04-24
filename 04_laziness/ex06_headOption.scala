package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.6 — LazyList.headOption (foldRight 로)
//
// 첫 원소가 있으면 Some 으로, 빈 LazyList 면 None.
// 책은 이 문제에서 직접 패턴 매칭이 아니라 foldRight 로 풀어보길 요구.
// 이유: foldRight 의 두 번째 인자가 by-name 이라는 점 덕분에 tail 을
// 아예 강제하지 않고 head 만 뽑아낼 수 있음을 체감하게 하려는 것.
//
// 시그니처
//   def headOption: Option[A]
// ══════════════════════════════════════════════════════════════════

extension [A](l: LazyList[A])
  def headOption: Option[A] = ???
