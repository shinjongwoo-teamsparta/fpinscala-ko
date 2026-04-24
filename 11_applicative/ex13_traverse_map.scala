package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.14 — map 을 traverse 로 유도
//
// Traverse 는 Functor 이므로 `map` 을 가져야 한다. 그런데 `traverse` 만
// 있으면 충분하다 — 항등 펑터 Id 위에서 돌리면 된다.
//
//   type Id[A] = A
//   given Applicative[Id] { unit(a) = a ; map2(a, b)(f) = f(a, b) }
//
//   fa.map(f) = fa.traverse[Id, B](f)
//
//   def map[F[_], A, B](T: Traverse[F])(fa: F[A])(f: A => B): F[B]
//
// 힌트:
//   · Id applicative 을 파일 안에서 한 번 만들어 주고
//   · T.traverse(fa)(a => f(a)) 에 그걸 `using` 으로 넘긴다
//
// 참고 — traverse 의 타입 시그니처
//   traverse[G: Applicative, A, B](fa: F[A])(f: A => G[B]): G[F[B]]
// 에서 G = Id 로 두면 Id[F[B]] = F[B] 가 되어 정확히 map 의 반환 타입.
// ══════════════════════════════════════════════════════════════════

object Ex13:

  def map[F[_], A, B](T: Traverse[F])(fa: F[A])(f: A => B): F[B] =
    ???
