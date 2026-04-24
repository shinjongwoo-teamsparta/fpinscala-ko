package ko.ch03

// ══════════════════════════════════════════════════════════════════
// Exercise 4.1 — map / getOrElse / flatMap / orElse / filter
//
// Option 에 다섯 개의 기본 combinator 를 정의한다. `_option.scala` 의
// Option enum 이 이 Ex01 의 static 함수로 위임하고 있으므로, 테스트는
// 그대로 `opt.map(f)` / `opt.getOrElse(d)` 형태로 호출된다.
//
// 힌트
// - map / filter 는 `Some` 일 때만 동작, `None` 은 그대로.
// - flatMap / orElse 는 map 과 getOrElse 만으로도 정의 가능
//   (명시적 매칭으로 풀어도 된다).
// - getOrElse, orElse 의 default 인자는 `=> B` (지연 평가).
//
// 시그니처
//   def map[A, B](o: Option[A], f: A => B): Option[B]
//   def getOrElse[A, B >: A](o: Option[A], default: => B): B
//   def flatMap[A, B](o: Option[A], f: A => Option[B]): Option[B]
//   def orElse[A, B >: A](o: Option[A], ob: => Option[B]): Option[B]
//   def filter[A](o: Option[A], f: A => Boolean): Option[A]
// ══════════════════════════════════════════════════════════════════

object Ex01:
  def map[A, B](o: Option[A], f: A => B): Option[B] = ???

  def getOrElse[A, B >: A](o: Option[A], default: => B): B = ???

  def flatMap[A, B](o: Option[A], f: A => Option[B]): Option[B] = ???

  def orElse[A, B >: A](o: Option[A], ob: => Option[B]): Option[B] = ???

  def filter[A](o: Option[A], f: A => Boolean): Option[A] = ???
