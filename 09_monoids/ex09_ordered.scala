package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.9 — ordered: IndexedSeq[Int] 가 오름차순 정렬인지 판정
//
// 단순한 foldLeft 로도 가능하지만, foldMapV 와 monoid 를 이용하면
// 분할·병합이 가능한 형태가 된다. 아이디어 : 각 원소를
// Option[Interval(ordered=true, min=i, max=i)] 로 들어올린 뒤,
// 두 Interval 을 합칠 때 "왼쪽 max <= 오른쪽 min" 이 성립하는지까지
// 함께 누적하는 monoid 를 설계한다.
//
// 시그니처
//   def ordered(ints: IndexedSeq[Int]): Boolean
//
// 힌트 : case class Interval(ordered: Boolean, min: Int, max: Int) 와
//       Monoid[Option[Interval]] 을 내부에 두고 foldMapV 를 호출.
// ══════════════════════════════════════════════════════════════════

object Ex09:
  def ordered(ints: IndexedSeq[Int]): Boolean = ???
