package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex04Test extends PropSuite:

  private lazy val M: Monad[[x] =>> Either[String, x]] = Ex04.eitherMonad[String]

  // 확장 메서드가 Either 의 인트린식 flatMap 에 가려지는 걸 피하기 위해
  // trait 의 `compose` 메서드를 경유해 동작을 확인한다.
  //   compose(f, g)(a) = f(a).flatMap(g)
  private def fm[A, B](r: Either[String, A])(f: A => Either[String, B]): Either[String, B] =
    val pipe: A => Either[String, B] = M.compose[A, A, B](a => Right(a), f)
    r match
      case Right(a) => pipe(a)
      case Left(e)  => Left(e)

  test("Ex04.eitherMonad.unit — Right 로 감싼다")(genSmallInt): a =>
    assertEquals(M.unit(a), Right(a))

  test("Ex04.eitherMonad.flatMap (via compose) — Right 는 함수 실행")(genSmallInt): a =>
    val r: Either[String, Int] = Right(a)
    assertEquals(fm(r)(x => Right(x + 1)), Right(a + 1))

  test("Ex04.eitherMonad.flatMap — Left 는 그대로 전파")(Gen.unit(())): _ =>
    val pipe: Int => Either[String, Int] = M.compose[Int, Int, Int](a => Left("boom"), x => Right(x + 1))
    assertEquals(pipe(0), Left("boom"))

  test("Ex04.eitherMonad — associativity 한 스텝")(genSmallInt): a =>
    val f: Int => Either[String, Int] = x => Right(x + 1)
    val g: Int => Either[String, Int] = x => Right(x * 2)
    val composed = M.compose[Int, Int, Int](f, g)
    // (a+1)*2 = 2a+2
    assertEquals(composed(a), Right((a + 1) * 2))

  test("Ex04.eitherMonad — compose 에서 Left 가 끼어들면 중단")(genSmallInt): a =>
    val f: Int => Either[String, Int] = _ => Left("oops")
    val g: Int => Either[String, Int] = x => Right(x * 2)
    val composed = M.compose[Int, Int, Int](f, g)
    assertEquals(composed(a), Left("oops"))
