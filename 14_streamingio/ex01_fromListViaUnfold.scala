package ko.ch14

// ══════════════════════════════════════════════════════════════════
// Exercise 15.1 — Pull.unfold 를 이용한 fromList / fromLazyList
//
// 이미 예제로 주어진 Pull.unfold (초깃값 R 과 "다음 한 step 을 만드는
// 함수" 로 Pull 을 엮는 콤비네이터) 를 재료로, 리스트·LazyList 를
// Pull 로 바꾸는 두 함수를 다시 정의해 본다.
//
// 시그니처
//   def fromListViaUnfold[O](os: List[O]): Pull[O, Unit]
//   def fromLazyListViaUnfold[O](os: LazyList[O]): Pull[O, Unit]
//
// 힌트
//   unfold 의 상태 R 을 "남은 리스트" 로 두고, 비어 있으면 Left,
//   hd :: tl 이면 Right((hd, tl)) 로 한 원소를 내보낸다.
// ══════════════════════════════════════════════════════════════════

object Ex01:
  def fromListViaUnfold[O](os: List[O]): Pull[O, Unit] = ???

  def fromLazyListViaUnfold[O](os: LazyList[O]): Pull[O, Unit] = ???
