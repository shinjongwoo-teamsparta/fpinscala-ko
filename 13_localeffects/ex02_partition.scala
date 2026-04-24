package ko.ch13

// ══════════════════════════════════════════════════════════════════
// Exercise 14.2 (1/2) — Immutable.partition
//
// 퀵소트의 `partition` 을 ST 모나드 안에서 구현. 배열 a 의 구간
// [l, r] 에서 인덱스 pivot 을 기준으로 삼아 작은 원소는 왼쪽에, 큰
// 원소는 오른쪽에 오도록 재배치하고, 최종 피벗 위치 j 를 돌려준다.
//
// 알고리즘 (책의 Mutable.quicksort 와 동일한 Lomuto 파티션)
//   1. pivotVal = a(pivot)
//   2. a(pivot) 을 a(r) 과 교환해 피벗을 오른쪽 끝으로 옮긴다.
//   3. STRef j := l 을 둔다.
//   4. i 를 l..<r 로 훑으면서 a(i) < pivotVal 이면
//        swap(i, j) 후 j += 1
//   5. 마지막으로 swap(j, r) — 피벗을 제자리에 꽂아 넣는다.
//   6. 최종 j 를 반환.
//
// 힌트
//   - `(l until r).foldLeft(ST[S, Unit](()))` 로 ST 액션을 순차적으로
//     접어 나간다. flatMap 을 통해 상태가 계속 이어진다.
//   - `if ... then ST[S, Unit](()) else ...` 로 조건 분기 가능.
//
// 시그니처
//   def partition[S](a: STArray[S, Int], l: Int, r: Int, pivot: Int)
//       : ST[S, Int]
// ══════════════════════════════════════════════════════════════════

object Ex02:
  def partition[S](a: STArray[S, Int], l: Int, r: Int, pivot: Int): ST[S, Int] =
    ???
