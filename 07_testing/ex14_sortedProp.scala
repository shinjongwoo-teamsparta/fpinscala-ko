package ko.ch07

// ══════════════════════════════════════════════════════════════════
// Exercise 8.14 — List.sorted 의 속성
//
// 이번에는 "속성을 직접 써 보는" 연습. 책 본문은 Prop.forAll 을 이용해
// 표준 라이브러리의 `List[Int].sorted` 가 실제로 정렬된 결과를 주는지,
// 원소 집합이 보존되는지를 검사한다.
//
// 아래 smallInt 와 smallIntList 는 Ex04 / Ex05 / Ex12 가 모두 풀렸다는
// 전제 하에 쓸 수 있는 Gen·SGen 이다. 시그니처와 검증 포인트는 다음과
// 같다.
//
//   val sortedProp: Prop
//
// sortedProp 은 다음 세 조건을 모두 만족해야 한다:
//   (1) ls = l.sorted 의 인접 쌍이 항상 오름차순.
//   (2) l 의 모든 원소가 ls 에 들어 있어야 한다.
//   (3) ls 의 모든 원소가 l 에 들어 있어야 한다.
//
// 즉, 정렬 후에도 원소의 **다중집합(multiset)** 이 보존되고 순서만
// 올라간다. (단순히 `_.sorted` 만 검사하면 empty 리스트에서 tail 이
// 비어 인접 쌍이 없으므로 조건 (1) 은 자동으로 참이라는 점에 주의.)
//
// 힌트
//   - Ex09.forAll 의 대상은 Gen 이지만, Prop.forAll 을 SGen 에 대해
//     확장해 둘 수도 있다. 여기서는 `smallInt.list` 를 명시적으로
//     "크기 10 짜리 Gen" 으로 평가해서 Prop 을 돌려도 충분하다.
//   - Prop 은 "boolean 으로 압축한 평가 함수" 만 있으면 된다.
// ══════════════════════════════════════════════════════════════════

object Ex14:
  // 아래 두 Gen 은 문제 풀이 편의상 미리 제공한다.
  // Ex04.choose 가 동작해야 smallInt 가 의미 있게 돌아간다.
  val smallInt: Gen[Int] = Ex04.choose(-10, 10)

  val sortedProp: Prop = ???
