package ko.ch03

// ══════════════════════════════════════════════════════════════════
// 03장 공용 ADT: Option
//
// 표준 라이브러리의 scala.Option 과 구분하기 위해 이 챕터의 파일들은
// `ko.ch03.Option` 을 사용한다. enum 정의와 companion 의 예제 함수
// (`mean`) 는 책이 이미 보여 준 코드.
//
// 책은 map / getOrElse / flatMap / orElse / filter 를 Option 의
// method 로 두지만, 본 학습본은 한 exercise = 한 파일 규약을 지키기
// 위해 아래 method 들이 곧장 Ex01 의 companion 함수를 호출하도록
// 하나의 thin wrapper 로 정의해 두었다. 학습자는 ex01_optionOps.scala
// 의 Ex01 object 안만 채우면 된다.
// ══════════════════════════════════════════════════════════════════

enum Option[+A]:
  case Some(get: A)
  case None

  def map[B](f: A => B): Option[B] = Ex01.map(this, f)
  def getOrElse[B >: A](default: => B): B = Ex01.getOrElse(this, default)
  def flatMap[B](f: A => Option[B]): Option[B] = Ex01.flatMap(this, f)
  def orElse[B >: A](ob: => Option[B]): Option[B] = Ex01.orElse(this, ob)
  def filter(f: A => Boolean): Option[A] = Ex01.filter(this, f)

object Option:

  // 책 예제 — 빈 시퀀스면 None, 아니면 평균.
  def mean(xs: Seq[Double]): Option[Double] =
    if xs.isEmpty then None
    else Some(xs.sum / xs.length)
