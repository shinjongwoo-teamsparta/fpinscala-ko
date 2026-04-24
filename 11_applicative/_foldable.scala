package ko.ch11

// ══════════════════════════════════════════════════════════════════
// 11장 공용 추상 — Foldable
//
// `Traverse[F]` 가 이 Foldable 을 상속하므로 함께 둔다.
// 책 10장의 Foldable 에서 foldMap/foldLeft/foldRight 기본 구현만 옮겨
// 왔다. `Traverse` 에서 학습자가 `foldMap` (Const 위 traverse 로),
// `foldLeft` (mapAccum 으로), `toList` 를 override 하게 된다.
// ══════════════════════════════════════════════════════════════════

trait Foldable[F[_]]:
  import Monoid.*

  extension [A](as: F[A])
    def foldRight[B](acc: B)(f: (A, B) => B): B =
      as.foldMap(a => (b: B) => f(a, b))(using endoMonoid[B])(acc)

    def foldLeft[B](acc: B)(f: (B, A) => B): B =
      as.foldMap(a => (b: B) => f(b, a))(using dualEndoMonoid[B])(acc)

    def foldMap[B](f: A => B)(using mb: Monoid[B]): B =
      as.foldRight(mb.empty)((a, b) => mb.combine(f(a), b))

    def toList: List[A] =
      as.foldRight(List.empty[A])(_ :: _)

  // ── helper monoids ────────────────────────────────────────────
  private def endoMonoid[A]: Monoid[A => A] = new:
    def combine(f: A => A, g: A => A) = f andThen g
    val empty: A => A = identity

  private def dualEndoMonoid[A]: Monoid[A => A] = new:
    def combine(f: A => A, g: A => A) = g andThen f
    val empty: A => A = identity
