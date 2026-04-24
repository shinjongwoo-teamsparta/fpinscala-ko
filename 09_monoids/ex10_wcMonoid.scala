package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.10 — 단어 개수 세기 monoid
//
// 문자열을 병렬로 분할해 단어 수를 세려면, 분할된 조각의 양 끝에 놓인
// "잘린 단어 조각(stub)" 을 이어 붙일 때 올바르게 한 단어로 합쳐지게
// 하는 월드뷰가 필요하다. 이를 위해 WC 라는 대수적 자료형을 도입한다.
//
//   Stub(chars)              : 아직 공백을 한 번도 보지 못한 조각.
//   Part(lStub, words, rStub): 공백을 본 적이 있는 조각. 좌·우 끝의
//                              미완성 stub 과 그 사이에 완성된 단어 수.
//
// 네 가지 결합 패턴 (Stub/Stub, Stub/Part, Part/Stub, Part/Part) 을
// 따라가며 monoid 법칙을 만족하도록 combine 을 설계.
//
// 시그니처
//   lazy val wcMonoid: Monoid[WC]
// ══════════════════════════════════════════════════════════════════

enum WC:
  case Stub(chars: String)
  case Part(lStub: String, words: Int, rStub: String)

object Ex10:
  lazy val wcMonoid: Monoid[WC] = ???
