package ko.ch04

// ══════════════════════════════════════════════════════════════════
// Exercise 5.11 — LazyList.unfold
//
// corecursive 생성자. 상태 state 와 "다음 원소 + 다음 상태" 를 주는
// 함수 f 로부터 LazyList 를 만든다.
//
//   f(state) = Some((a, s1)) 이면 a 를 내놓고 s1 로 재귀
//   f(state) = None          이면 거기서 종료 (empty)
//
// unfold 는 fold 의 "쌍대" (dual) — fold 는 구조를 소비해서 값을
// 만들고, unfold 는 값에서 구조를 펼쳐 낸다. 이걸 바탕으로 다음
// exercise 들에서 ones/from/continually/fibs/map/take/takeWhile/zipAll
// 을 모두 표현할 수 있다.
//
// 시그니처
//   def unfold[A, S](state: S)(f: S => Option[(A, S)]): LazyList[A]
// ══════════════════════════════════════════════════════════════════

extension (ll: LazyList.type)
  def unfold[A, S](state: S)(f: S => Option[(A, S)]): LazyList[A] = ???
