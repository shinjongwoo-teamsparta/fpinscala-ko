package ko.ch09

// ══════════════════════════════════════════════════════════════════
// Exercise 10.15 (+ 기반) — Foldable 타입클래스
//
// "무언가를 접어낼 수 있는" 고차 타입 F[_] 에 대한 공통 인터페이스.
// foldRight/foldLeft/foldMap 셋 중 하나만 override 하면 나머지는 여기
// default 구현으로 떨어지도록 상호 유도 관계를 설계하는 것이 핵심이다.
//
// 다섯 default 메서드를 모두 채우되, 서로를 호출해 정의할 수 있음을
// 유념. combineAll 과 toList 는 foldLeft/foldRight 위에 올라간다.
//
// 관계 (한 가지 타당한 선택):
//   foldRight = foldMap  (+ dual(endoMonoid[B]))
//   foldLeft  = foldMap  (+ endoMonoid[B])
//   foldMap   = foldRight(mb.empty)((a, b) => mb.combine(f(a), b))
//   combineAll= foldLeft(ma.empty)(ma.combine)
//   toList    = foldRight(Nil)(_ :: _)
//
// 각 Foldable 인스턴스(ex17 ~ ex19) 는 위 다섯 중 필요한 것만 override.
// ══════════════════════════════════════════════════════════════════

trait Foldable[F[_]]:
  import Monoid.dual

  extension [A](as: F[A])
    def foldRight[B](acc: B)(f: (A, B) => B): B = ???

    def foldLeft[B](acc: B)(f: (B, A) => B): B = ???

    def foldMap[B](f: A => B)(using mb: Monoid[B]): B = ???

    def combineAll(using ma: Monoid[A]): A = ???

    def toList: List[A] = ???
