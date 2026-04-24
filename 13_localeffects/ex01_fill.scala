package ko.ch13

// ══════════════════════════════════════════════════════════════════
// Exercise 14.1 — STArray.fill
//
// `xs: Map[Int, A]` 의 각 (k, v) 쌍에 대해 배열의 k 번째 칸에 v 를 써
// 넣는 ST 액션을 반환. map 의 **모든** 쌍이 순차적으로 반영돼야 한다.
//
// 책 본문에서는 STArray 의 메서드로 두지만, 여기서는 exercise 독립성을
// 위해 STArray 바깥에 함수로 둔다. 공개 API(write)만으로 충분히 구현할
// 수 있으므로 캡슐화를 깨지 않는다.
//
// 힌트
//   - Map 을 foldRight / foldLeft 로 순회하면서 각 단계의 ST 액션을
//     flatMap 으로 이어 붙이면 된다. 초깃값은 ST[S, Unit](()) — "아무
//     것도 안 하는" 액션.
//   - 이어 붙이는 순서가 결과에 영향을 주지 않는다(같은 key 가 두 번
//     나올 수 없으므로). 어느 쪽이든 좋다.
//
// 시그니처
//   def fill[S, A](arr: STArray[S, A], xs: Map[Int, A]): ST[S, Unit]
// ══════════════════════════════════════════════════════════════════

object Ex01:
  def fill[S, A](arr: STArray[S, A], xs: Map[Int, A]): ST[S, Unit] =
    ???
