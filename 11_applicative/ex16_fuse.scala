package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.17 — fuse
//
// 같은 구조 fa 를 두 번 traverse 하는 대신, 두 변환을 한 번에 섞어서
// 수행한다 — "두 번 훑기" 를 "한 번 훑기" 로.
//
//   def fuse[F[_], M[_], N[_], A, B](T: Traverse[F])(
//     fa: F[A]
//   )(f: A => M[B], g: A => N[B])(
//     using m: Applicative[M], n: Applicative[N]
//   ): (M[F[B]], N[F[B]])
//
// 힌트 — 두 Applicative 의 `product` 를 만들어서 한 번에 traverse:
//   T.traverse[[x] =>> (M[x], N[x]), B](fa)(a => (f(a), g(a)))(using m.product(n))
//
// 위 `m.product(n)` 은 Applicative.product (Exercise 12.8 결과).
// 학습자가 이미 Ex06.product 를 만들었다면 그것을 써도 좋다.
// ══════════════════════════════════════════════════════════════════

object Ex16:

  def fuse[F[_], M[_], N[_], A, B](T: Traverse[F])(
    fa: F[A]
  )(f: A => M[B], g: A => N[B])(
    using m: Applicative[M], n: Applicative[N]
  ): (M[F[B]], N[F[B]]) =
    ???
