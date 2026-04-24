package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.20 — Monad 합성 (Traverse 를 가진 쪽의 도움을 빌려)
//
// Applicative 는 항상 합성된다(12.9). Monad 는 일반적으로 합성되지 않는다.
// 하지만 **안쪽 Monad H 가 Traverse 이기도 하면** 합성이 가능하다:
//
//   def composeM[G[_], H[_]](using G: Monad[G], H: Monad[H], T: Traverse[H]):
//     Monad[[x] =>> G[H[x]]]
//
// 핵심 아이디어:
//   flatMap(gha)(f):
//     gha : G[H[A]],  f : A => G[H[B]]
//
//     G.flatMap(gha) { ha =>
//       T.traverse(ha)(f)    // => G[H[G[H[B]]]]  -- 잠깐, 아니네. 아래 참고.
//       ...
//     }
//
// 올바른 풀이:
//   G.flatMap(gha)(ha =>
//     G.map(T.traverse(ha)(f))(H.join)
//   )
//
// 여기서 `T.traverse(ha)(f)` : G[H[H[B]]], `G.map(...)(H.join)` 으로
// 안쪽 H[H[B]] 를 H[B] 로 납작하게.
//
// 힌트 — trait 의 extension `flatMap` 과 바깥 `G.flatMap` 을 혼동하기
// 쉽다. `G.flatMap(...)` 처럼 명시적 호출을 쓰는 편이 안전하다.
// ══════════════════════════════════════════════════════════════════

object Ex18:

  def composeM[G[_], H[_]](using G: Monad[G], H: Monad[H], T: Traverse[H]):
    Monad[[x] =>> G[H[x]]] =
    ???
