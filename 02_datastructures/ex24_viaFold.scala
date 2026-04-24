package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.27 — size / depth / map (via fold)
//
// ex23 의 fold 위에 세 함수를 각자 정의해 본다. Tree 위 여러 재귀를
// 한 콤비네이터로 통일할 수 있음을 체감하기.
//
// 모두 extension 구문으로.
// ══════════════════════════════════════════════════════════════════

extension [A](t: Tree[A])
  def sizeViaFold: Int = ???
  def depthViaFold: Int = ???
  def mapViaFold[B](f: A => B): Tree[B] = ???
