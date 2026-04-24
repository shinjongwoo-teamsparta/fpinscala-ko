package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.16 — reverse
//
// Traverse 의 `reverse` 는 "형태는 그대로, 원소만 뒤집기" — List 면 List
// 뒤집기, Tree 면 트리 형태는 유지하면서 dfs 순서 원소를 역순으로 재배치.
//
//   def reverse[F[_], A](T: Traverse[F])(fa: F[A]): F[A]
//
// 힌트 — mapAccum 으로 두 줄:
//   fa.mapAccum(fa.toList.reverse) {
//     case (_, h :: t) => (h, t)
//     case (_, Nil)    => sys.error("unreachable")
//   }._1
//
// 증명 스케치: toList(reverse(fa)) == toList(fa).reverse. 책 12.16 설명 참고.
// ══════════════════════════════════════════════════════════════════

object Ex15:

  def reverse[F[_], A](T: Traverse[F])(fa: F[A]): F[A] =
    ???
