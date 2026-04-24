package ko.ch01

import scala.annotation.tailrec

// ══════════════════════════════════════════════════════════════════
// Exercise 2.2 — 다형 isSorted
//
// 배열이 주어진 비교 함수 gt 기준으로 오름차순 정렬되었는지 검사.
//   gt(a, b) == true  ⇔  "a가 b보다 크다" (즉 이 경우 a가 b 뒤에 있어야 함)
//
// 시그니처
//   def isSorted[A](as: Array[A], gt: (A, A) => Boolean): Boolean
//
// 요구사항
//   * 원소 수가 0 또는 1이면 항상 true.
//   * 인접한 두 원소 중 앞 원소가 "크면"(gt가 true) 정렬 위반.
//   * 꼬리재귀 구현 권장.
// ══════════════════════════════════════════════════════════════════

object Ex02:
  def isSorted[A](as: Array[A], gt: (A, A) => Boolean): Boolean = 
    @tailrec
    def loop(n:Int):Boolean = 
      if n >= as.length then true
      else if gt(as(n-1), as(n)) then false
      else loop(n+1)
    
    loop(1)
  
