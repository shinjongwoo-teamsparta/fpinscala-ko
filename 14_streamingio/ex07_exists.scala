package ko.ch14

// ══════════════════════════════════════════════════════════════════
// Exercise 15.7 — Pipe 로서의 exists / existsHalting
//
// Pipe[I, O] = Stream[I] => Stream[O] 형태의 변환기 두 개를 만든다.
//
// exists(f)
//   입력 스트림의 각 원소에 f 를 적용해 "지금까지 한 번이라도 참이었나"
//   의 boolean 누적을 매 step 마다 내보낸다. Monoid.booleanOr 기반 tally
//   로 보면 편하다.
//
//   예) 입력: 1, 2, 3, 4 / f = _ > 2  →  false, false, false, true, true
//   (맨 앞은 m.empty = false)
//
// existsHalting(f)
//   exists 와 의미는 같지만, **참이 한 번 관찰되면 그 뒤로는 멈춰야 한다**
//   — 즉, 출력은 처음으로 true 가 나오는 그 순간까지의 boolean 들만.
//
//   예) 입력: 1, 2, 3, 4 / f = _ > 2  →  false, false, false, true
//
// 시그니처
//   def exists[I](f: I => Boolean): Pipe[I, Boolean]
//   def existsHalting[I](f: I => Boolean): Pipe[I, Boolean]
//
// 힌트
//   exists:
//     src.map(f) 로 Boolean 스트림을 만든 뒤
//     .toPull.tally(using Monoid.booleanOr).toStream
//   (위의 tally 는 Ex04 에서 구현한 것을 쓴다. 학습자 구현이 없다면
//   테스트가 fail 하니 Ex04 를 먼저 풀자.)
//
//   existsHalting:
//     exists 를 먼저 돌린 결과를 "처음 true 까지만" 잘라내는 Pipe 로
//     끝내면 된다. 다양한 방식이 가능하다 (takeThrough + dropWhile,
//     takeWhile(!_) 뒤 take(1) 등).
// ══════════════════════════════════════════════════════════════════

object Ex07:
  def exists[I](f: I => Boolean): Pipe[I, Boolean] = ???

  def existsHalting[I](f: I => Boolean): Pipe[I, Boolean] = ???
