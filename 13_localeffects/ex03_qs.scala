package ko.ch13

// ══════════════════════════════════════════════════════════════════
// Exercise 14.2 (2/2) — Immutable.qs + quicksort
//
// 앞에서 만든 `Ex02.partition` 을 써서 재귀적 퀵소트를 구현하고,
// 최종적으로 List[Int] 를 정렬하는 **순수 함수** `quicksort` 까지 만든다.
//
// `qs`
//   - l < r 이면 [l, r] 구간을 partition 으로 나누고 양쪽을 재귀 호출.
//   - 그렇지 않으면 아무 것도 안 하는 ST 액션 (`ST[S, Unit](())`).
//
// `quicksort`
//   - 입력이 비어 있으면 그대로 반환.
//   - 그렇지 않으면 `ST.run([s] => () => ...)` 으로 다형 람다를 만든 뒤,
//     for-comprehension 으로
//         1) STArray.fromList 로 배열을 만들고
//         2) arr.size 로 길이를 뽑고
//         3) qs(arr, 0, size - 1) 로 제자리 정렬하고
//         4) arr.freeze 로 불변 List 로 꺼낸다.
//     S 에 대해 다형인 람다이므로 STArray 는 밖으로 탈출할 수 없고
//     결과 List 만 빠져나온다.
//
// 시그니처
//   def qs[S](a: STArray[S, Int], l: Int, r: Int): ST[S, Unit]
//   def quicksort(xs: List[Int]): List[Int]
// ══════════════════════════════════════════════════════════════════

object Ex03:
  import Ex02.partition

  def qs[S](a: STArray[S, Int], l: Int, r: Int): ST[S, Unit] =
    ???

  def quicksort(xs: List[Int]): List[Int] =
    ???
