package ko.ch11

// ══════════════════════════════════════════════════════════════════
// 11장 공용 ADT — State[S, +A]
//
// Traverse 의 `mapAccum`, `zipWithIndex`, `foldLeft`(via mapAccum),
// `toList`(via mapAccum), `reverse` 와 `Applicative.stateMonad` 에서
// 쓴다.
//
// 이 챕터가 독립 컴파일되도록 최소 이식. opaque type + run + map /
// map2 / flatMap + unit / get / set / modify 만 제공한다.
//
// 주의 — 이름 충돌
// ---------------
// ko.common / ko.ch05 에도 State 가 있지만 패키지가 달라 충돌하지 않는다.
// 이 파일의 State 는 `ko.ch11.State`.
// ══════════════════════════════════════════════════════════════════

opaque type State[S, +A] = S => (A, S)

object State:
  extension [S, A](underlying: State[S, A])
    def run(s: S): (A, S) = underlying(s)

    def map[B](f: A => B): State[S, B] =
      flatMap(a => unit(f(a)))

    def map2[B, C](sb: State[S, B])(f: (A, B) => C): State[S, C] =
      for
        a <- underlying
        b <- sb
      yield f(a, b)

    def flatMap[B](f: A => State[S, B]): State[S, B] =
      s =>
        val (a, s1) = underlying(s)
        f(a)(s1)

  def apply[S, A](f: S => (A, S)): State[S, A] = f

  def unit[S, A](a: A): State[S, A] =
    s => (a, s)

  def get[S]: State[S, S] = s => (s, s)

  def set[S](s: S): State[S, Unit] = _ => ((), s)

  def modify[S](f: S => S): State[S, Unit] =
    for
      s <- get
      _ <- set(f(s))
    yield ()
