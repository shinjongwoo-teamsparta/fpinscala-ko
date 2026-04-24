package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.6 — Validated Applicative
//
// Validated 는 Either 와 닮았지만 **Applicative 일 때** 두 Invalid 의 오류를
// 모아서 누적한다 — Monad 가 아닌 Applicative 만이 가능한 특유의 행동.
//
//   enum Validated[+E, +A]:
//     case Valid(get: A)
//     case Invalid(error: E)
//
// Applicative[Validated[E, _]] 를 구현하라. 단 `E` 에 Monoid 가 있어야
// 두 Invalid 의 error 를 combine 할 수 있다.
//
//   def validatedApplicative[E](using m: Monoid[E]): Applicative[Validated[E, _]]
//
// 힌트 — `map2` 케이스 분석:
//   · (Valid a,  Valid b )    → Valid(f(a, b))
//   · (Invalid e1, Invalid e2) → Invalid(m.combine(e1, e2))
//   · (Invalid e, _)           → 그대로
//   · (_, Invalid e)           → 그대로
//
// 테스트는 `Monoid[List[String]]` 를 사용. 두 Invalid 가 List 로 합쳐져
// 야 한다. `Valid` 의 `unit` 은 `Valid(a)`.
// ══════════════════════════════════════════════════════════════════

object Ex05:
  import Applicative.Validated

  def validatedApplicative[E](using m: Monoid[E]): Applicative[[x] =>> Validated[E, x]] =
    ???
