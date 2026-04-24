package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.12 — sequenceMap
//
// List 에 대한 sequence 처럼, Map 의 "값 자리" 에 있는 F[V] 를 바깥으로
// 끌어낸다.
//
//   def sequenceMap[F[_], K, V](F: Applicative[F])(ofa: Map[K, F[V]]):
//     F[Map[K, V]]
//
// 힌트:
//   · Map 은 foldLeft 가 된다. unit(Map.empty) 부터 시작해 각 (k, fv)
//     마다 map2 로 `acc + (k -> v)` 를 누적.
// ══════════════════════════════════════════════════════════════════

object Ex08:

  def sequenceMap[F[_], K, V](F: Applicative[F])(ofa: Map[K, F[V]]): F[Map[K, V]] =
    ???
