package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.15 / Traverse → Foldable
//
// Traverse 는 Foldable 이기도 하다. `foldMap` 은 Const 위의 traverse 로
// 얻어지고, `foldLeft` 와 `toList` 는 `mapAccum` 으로 얻어진다.
//
//   def foldLeft[F[_], A, B](T: Traverse[F])(fa: F[A])(acc: B)(f: (B, A) => B): B
//   def toList[F[_], A](T: Traverse[F])(fa: F[A]): List[A]
//
// 힌트 — mapAccum 의 시그니처:
//   mapAccum[S, B](s: S)(f: (A, S) => (B, S)): (F[B], S)
//
// foldLeft:
//   fa.mapAccum(acc)((a, b) => ((), f(b, a)))._2
//
// toList:
//   fa.mapAccum(List[A]())((a, s) => ((), a :: s))._2.reverse
//
// (문제를 단순화하기 위해 이 파일에서는 foldLeft 와 toList 두 개를 푼다.)
// ══════════════════════════════════════════════════════════════════

object Ex14:

  def foldLeft[F[_], A, B](T: Traverse[F])(fa: F[A])(acc: B)(f: (B, A) => B): B =
    ???

  def toList[F[_], A](T: Traverse[F])(fa: F[A]): List[A] =
    ???
