package ko.ch05

// ══════════════════════════════════════════════════════════════════
// Exercise 6.10 — State.map / map2 / flatMap (+ unit, sequence)
//
// RNG 에서 만든 map/map2/flatMap 을 상태 타입 S 에 대해 일반화한 버전.
// 시그니처의 자리에 RNG 대신 임의의 S 가 들어갈 뿐 구현 패턴은 똑같다.
//
// 구조상 State 의 콤비네이터는 extension method 로 붙이는 쪽이 자연스럽다.
// (이미 _state.scala 에 `run` 하나만 달아 뒀다.) 이 파일에서는 그 extension
// 블록을 이어 붙이는 형태로 map/map2/flatMap 을 확장하고, companion object
// 안에 unit/sequence 를 추가한다.
//
// 시그니처 (State 의 extension 스코프 내에서)
//   def map[B](f: A => B): State[S, B]
//   def map2[B, C](sb: State[S, B])(f: (A, B) => C): State[S, C]
//   def flatMap[B](f: A => State[S, B]): State[S, B]
//
// companion 에 추가
//   def unit[S, A](a: A): State[S, A]
//   def sequence[S, A](actions: List[State[S, A]]): State[S, List[A]]
//
// (참고: Candy 를 풀 때 편하도록 get, set, modify, traverse 도 함께
// 얹어 두면 ex11 에서 재사용하기 좋다.)
// ══════════════════════════════════════════════════════════════════

object Ex09:
  extension [S, A](underlying: State[S, A])
    def map[B](f: A => B): State[S, B] = ???

    def map2[B, C](sb: State[S, B])(f: (A, B) => C): State[S, C] = ???

    def flatMap[B](f: A => State[S, B]): State[S, B] = ???

  def unit[S, A](a: A): State[S, A] = ???

  def sequence[S, A](actions: List[State[S, A]]): State[S, List[A]] = ???
