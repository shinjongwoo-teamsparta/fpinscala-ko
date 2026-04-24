package ko.ch09

// ══════════════════════════════════════════════════════════════════
// mapMergeMonoid — 값이 monoid 인 Map 의 monoid
//
// 두 Map[K, V] 를 합칠 때, 같은 키에 대해서는 값끼리 mv.combine,
// 한쪽에만 있는 키는 그 값을 그대로 가져간다. 항등원은 빈 Map.
//
// 이 인스턴스가 있으면 "값이 또다시 monoid 인 Map" 을 재귀적으로
// 쌓을 수 있어 ex15 의 bag 이나 복합 통계 계산이 아주 간결해진다.
// ══════════════════════════════════════════════════════════════════

object Ex14:
  given mapMergeMonoid[K, V](using mv: Monoid[V]): Monoid[Map[K, V]] with
    def combine(a: Map[K, V], b: Map[K, V]): Map[K, V] = ???
    val empty: Map[K, V] = ???
