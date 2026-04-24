package ko.ch14

// ══════════════════════════════════════════════════════════════════
// Stream[O] / Pipe[I, O]
//
// Pull[O, Unit] 를 "끝날 때 돌려줄 게 없는 순수 스트림" 으로 본 것이
// Stream[O]. opaque 로 감싼 뒤 toPull / toStream 으로 왕복한다.
//
// Pipe[I, O] 는 Stream[I] => Stream[O] — 즉, 스트림 변환기.
// ══════════════════════════════════════════════════════════════════

opaque type Stream[+O] = Pull[O, Unit]

object Stream:
  def apply[O](os: O*): Stream[O] =
    Pull.fromList(os.toList)

  // Pull[O, Unit] → Stream[O] 방향 변환. opaque 라 이 모듈 안에서만 가능.
  extension [O](self: Pull[O, Unit])
    def toStream: Stream[O] = self

  extension [O](self: Stream[O])
    /** 내부의 Pull 로 환원. */
    def toPull: Pull[O, Unit] = self

    def fold[A](init: A)(f: (A, O) => A): A =
      self.fold(init)(f)(1)

    def toList: List[O] =
      self.toList

    def take(n: Int): Stream[O] =
      self.take(n).void

    def filter(p: O => Boolean): Stream[O] =
      self.filter(p).toStream

    def map[O2](f: O => O2): Stream[O2] =
      self.mapOutput(f)

    def ++(that: => Stream[O]): Stream[O] =
      self >> that

    /** 조합 편의: pipe 를 통과시켜 새 Stream 을 얻는다. */
    def pipeThrough[O2](p: Pipe[O, O2]): Stream[O2] = p(self)

type Pipe[-I, +O] = Stream[I] => Stream[O]
