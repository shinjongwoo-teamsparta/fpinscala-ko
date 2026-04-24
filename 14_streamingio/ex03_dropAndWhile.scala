package ko.ch14

// ══════════════════════════════════════════════════════════════════
// Exercise 15.3 — drop / takeWhile / dropWhile
//
// take 의 쌍 둘과 "조건을 만족하는 동안" 버전 두 개를 정의한다. 책의
// 메서드 형태를 그대로 재현하되, 챕터 구조상 standalone function 으로
// 받아본다.
//
// 시그니처
//   def drop[O, R](p: Pull[O, R], n: Int): Pull[O, R]
//
//   // 조건을 만족하는 동안의 출력은 내보낸 Pull, 끝나면 "남은 Pull" 을
//   // 결과로 돌려준다.
//   def takeWhile[O, R](p: Pull[O, R])(f: O => Boolean): Pull[O, Pull[O, R]]
//
//   // 조건이 만족되는 동안은 아무것도 내보내지 않고 버리며, 그 뒤
//   // "남은 Pull" 을 결과로 돌려준다.
//   def dropWhile[O, R](p: Pull[O, R])(f: O => Boolean): Pull[Nothing, Pull[O, R]]
//
// 힌트
//   세 함수 모두 p.uncons.flatMap { case Left(r) => ... ; case Right((hd, tl)) => ... }
//   형태로 하나씩 재귀.
// ══════════════════════════════════════════════════════════════════

object Ex03:
  def drop[O, R](p: Pull[O, R], n: Int): Pull[O, R] = ???

  def takeWhile[O, R](p: Pull[O, R])(f: O => Boolean): Pull[O, Pull[O, R]] = ???

  def dropWhile[O, R](p: Pull[O, R])(f: O => Boolean): Pull[Nothing, Pull[O, R]] = ???
