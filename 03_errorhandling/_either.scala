package ko.ch03

import scala.util.control.NonFatal

// ══════════════════════════════════════════════════════════════════
// 03장 공용 ADT: Either
//
// scala 표준 Either 와 이름이 겹치므로 이 챕터 내부에서는 `ko.ch03.Either`
// 를 사용한다. enum 정의와 companion 의 예제 함수(mean, safeDiv,
// catchNonFatal) 는 책이 이미 보여 준 코드.
//
// map / flatMap / orElse / map2 는 Ex06 의 static 함수에 위임하는
// thin wrapper 로 정의돼 있다. 학습자는 ex06_eitherOps.scala 의
// Ex06 object 안만 채우면 된다.
// ══════════════════════════════════════════════════════════════════

enum Either[+E, +A]:
  case Left(get: E)
  case Right(get: A)

  def map[B](f: A => B): Either[E, B] = Ex06.map(this, f)
  def flatMap[EE >: E, B](f: A => Either[EE, B]): Either[EE, B] = Ex06.flatMap(this, f)
  def orElse[EE >: E, B >: A](b: => Either[EE, B]): Either[EE, B] = Ex06.orElse(this, b)
  def map2[EE >: E, B, C](b: Either[EE, B])(f: (A, B) => C): Either[EE, C] =
    Ex06.map2(this, b)(f)

object Either:

  def mean(xs: IndexedSeq[Double]): Either[String, Double] =
    if xs.isEmpty then Left("mean of empty list!")
    else Right(xs.sum / xs.length)

  def safeDiv(x: Int, y: Int): Either[Throwable, Int] =
    try Right(x / y)
    catch case NonFatal(t) => Left(t)

  def catchNonFatal[A](a: => A): Either[Throwable, A] =
    try Right(a)
    catch case NonFatal(t) => Left(t)
