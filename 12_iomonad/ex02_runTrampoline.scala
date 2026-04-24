package ko.ch12

// ══════════════════════════════════════════════════════════════════
// Exercise 13.2 — runTrampoline : Free[Function0, A] → A
//
// F 를 `Function0` (즉 `() => _`) 로 고정한 특수 인터프리터. 지연 연산
// 이외의 effect 는 없으므로 Monad 인스턴스에 기대지 않고 순수한 꼬리재귀
// 루프로 해석할 수 있다. 이 구조가 IO2a/IO2b 에서 보여 준 "트램폴린"
// 그 자체다 — 그래서 이름도 runTrampoline.
//
// 시그니처 (_free.scala 의 extension 에서 이 함수로 forwarding):
//
//   def runTrampoline[A](fa: Free[Function0, A]): A
//
// 요구 조건:
//   - 반드시 스택-세이프. 즉 `@annotation.tailrec` 꼬리재귀 루프여야 하고,
//     깊게 중첩된 FlatMap 도 StackOverflow 없이 돌아야 한다. (책이 이
//     요구조건을 명시한다.)
//
// 힌트 — 세 가지 경우만 처리하면 된다:
//   case Return(a)      → 그대로 a
//   case Suspend(ta)    → ta()  (Function0 의 apply 만)
//   case FlatMap(x, f)  → x 의 모양으로 한 번 더 갈라, 오른쪽으로 재결합.
// ══════════════════════════════════════════════════════════════════

object Ex02:

  // 풀이 시 반드시 `@annotation.tailrec` 을 붙여 꼬리재귀 루프임을
  // 컴파일러에 체크받을 것. (stub 에는 붙이지 않는다 — `???` 만 있는
  // 본문에 재귀 호출이 없으면 컴파일러 체크가 의미를 잃고, 버전에 따라
  // annotation 과 충돌할 수도 있다.)
  def runTrampoline[A](fa: Free[Function0, A]): A =
    ???
