package ko.ch11

// ══════════════════════════════════════════════════════════════════
// 11장 (책의 12장) 공용 추상 — Traverse
//
// Traverse 는 Functor + Foldable 을 겸하는 컬렉션 추상. 핵심 메서드는
//
//   traverse[G[_]: Applicative, A, B](fa: F[A])(f: A => G[B]): G[F[B]]
//
// 하나이고, 이로부터 `sequence`, `map`, `foldMap`, `foldLeft`, `toList`,
// `mapAccum`, `zipWithIndex`, `reverse`, `fuse`, 두 Traverse 의 합성까지
// 모두 유도된다.
//
// 학습자가 푸는 곳:
//   · ex13_traverse_map.scala       — map (via traverse[Id])
//   · ex14_traverse_foldable.scala  — foldLeft, toList (via mapAccum)
//   · ex15_reverse.scala            — reverse
//   · ex16_fuse.scala               — fuse
//   · ex17_compose_traverse.scala   — compose (두 Traverse 합성)
//
// 인스턴스(List/Option/Tree/Map) 는 ex09–ex12 에서 각각.
//
// 이 파일의 trait 는 `traverse` 와 `sequence` 를 서로를 통해 정의하되,
// 학습자가 구현할 파생 메서드들은 `???` 로 남겨 둔다.
// ══════════════════════════════════════════════════════════════════

import Applicative.Const

trait Traverse[F[_]] extends Functor[F], Foldable[F]:
  self =>

  extension [A](fa: F[A])
    def traverse[G[_]: Applicative, B](f: A => G[B]): G[F[B]] =
      fa.map(f).sequence

  extension [G[_]: Applicative, A](fga: F[G[A]])
    def sequence: G[F[A]] =
      fga.traverse(ga => ga)

  // `map` 은 traverse 를 Id 위에서 돌리면 얻어진다 — 12.14. 학습자는
  // ex13_traverse_map.scala 에서 자기 판본을 `Ex13.map` 으로 짠다.
  extension [A](fa: F[A])
    def map[B](f: A => B): F[B] = ???

    override def foldMap[B](f: A => B)(using mb: Monoid[B]): B =
      fa.traverse[[x] =>> Const[B, x], Nothing](f)

    override def foldLeft[B](acc: B)(f: (B, A) => B): B = ???

    override def toList: List[A] = ???

    // mapAccum 은 State 위의 traverse. 책이 증명 없이 제공해 주는 도구.
    def mapAccum[S, B](s: S)(f: (A, S) => (B, S)): (F[B], S) =
      fa.traverse(a =>
        for
          s1 <- State.get[S]
          (b, s2) = f(a, s1)
          _  <- State.set(s2)
        yield b
      ).run(s)

    def zipWithIndex: F[(A, Int)] =
      fa.mapAccum(0)((a, s) => ((a, s), s + 1))(0)

    def reverse: F[A] = ???

    def fuse[M[_], N[_], B](f: A => M[B], g: A => N[B])(
      using m: Applicative[M], n: Applicative[N]
    ): (M[F[B]], N[F[B]]) = ???

  // 두 Traverse 의 합성 — 12.18
  def compose[G[_]: Traverse]: Traverse[[x] =>> F[G[x]]] = new:
    extension [A](fa: F[G[A]])
      override def traverse[H[_]: Applicative, B](f: A => H[B]): H[F[G[B]]] =
        ???

// Tree ADT — 책 원본과 동일. exercise 11 (treeTraverse) 에서 사용.
case class Tree[+A](head: A, tail: List[Tree[A]])

object Traverse:
  // listTraverse/optionTraverse/treeTraverse/mapTraverse 각 given 의 traverse
  // 본체는 `???` 로 두고, 학습자는 exNN_*_traverse.scala 에서 자기 판본을
  // `ExNN.xxxTraverse` 로 만들어 테스트한다.

  given listTraverse: Traverse[List] with
    extension [A](as: List[A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[List[B]] =
        ???

  given optionTraverse: Traverse[Option] with
    extension [A](oa: Option[A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[Option[B]] =
        ???

  given treeTraverse: Traverse[Tree] = new:
    extension [A](ta: Tree[A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[Tree[B]] =
        ???

  given mapTraverse[K]: Traverse[[x] =>> Map[K, x]] with
    extension [A](m: Map[K, A])
      override def traverse[G[_]: Applicative, B](f: A => G[B]): G[Map[K, B]] =
        ???
