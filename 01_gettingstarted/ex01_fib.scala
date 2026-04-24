package ko.ch01

import scala.annotation.tailrec

// ══════════════════════════════════════════════════════════════════
// Exercise 2.1 — 피보나치 수 (n번째 항)
//
//   fib(0) = 0
//   fib(1) = 1
//   fib(n) = fib(n - 1) + fib(n - 2)   (n >= 2)
//
// 요구사항
//   * 지역 재귀 함수(local helper)를 이용해 꼬리재귀(@annotation.tailrec)로
//     구현할 것. 스택 안전성이 목적이므로 단순 재귀(fib(n-1)+fib(n-2))는 지양.
//
// 힌트
//   * 두 개의 누적값(이전 값, 현재 값)을 들고 n번 굴리면 된다.
// ══════════════════════════════════════════════════════════════════

object Ex01:
  def fib(n: Int): Int = 
    @tailrec
    def loop(i: Int, cur: Int, next: Int):Int =
      if i>=n then cur
      else loop(i+1, next, cur+next)
    loop(0, 0, 1)
    