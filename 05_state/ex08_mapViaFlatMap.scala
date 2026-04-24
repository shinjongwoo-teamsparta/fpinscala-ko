package ko.ch05

// ══════════════════════════════════════════════════════════════════
// Exercise 6.9 — RNG.mapViaFlatMap / map2ViaFlatMap
//
// flatMap 이 map, map2 보다 "강한" 콤비네이터라는 사실을 몸으로 확인.
// unit 과 flatMap 만으로 map 과 map2 를 다시 구현한다.
//
// 시그니처
//   def mapViaFlatMap[A, B](r: Rand[A])(f: A => B): Rand[B]
//   def map2ViaFlatMap[A, B, C](ra: Rand[A], rb: Rand[B])(f: (A, B) => C): Rand[C]
// ══════════════════════════════════════════════════════════════════

object Ex08:
  import RNG.Rand

  def mapViaFlatMap[A, B](r: Rand[A])(f: A => B): Rand[B] = ???

  def map2ViaFlatMap[A, B, C](ra: Rand[A], rb: Rand[B])(f: (A, B) => C): Rand[C] = ???
