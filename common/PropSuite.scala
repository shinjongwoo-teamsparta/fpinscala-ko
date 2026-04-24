package ko.common

import ko.common.Prop.*
import ko.common.Prop.Result.*
import munit.*
import munit.internal.FutureCompat.*

import scala.annotation.nowarn
import scala.util.{Success, Try}

// ──────────────────────────────────────────────────────────────────
// PropSuite — 속성 기반 테스트를 munit과 이어 주는 베이스 클래스.
// `test[A](name)(gen)(body)` 형태로 쓰며, body가 assert*로 throw 없이
// 끝나면 property가 모든 테스트 케이스에서 통과한 것으로 간주.
// ──────────────────────────────────────────────────────────────────

trait PropSuite extends FunSuite:
  def test[A](name: String)(a: Gen[A])(f: A => Unit)(implicit loc: Location): Unit =
    val g: A => Boolean =
      a =>
        f(a)
        true
    val prop = forAll[A](a)(g)
    test(new TestOptions(name, Set.empty, loc))(prop.check())

  override def munitTestTransforms: List[TestTransform] =
    super.munitTestTransforms :+ scalaCheckPropTransform

  private val scalaCheckPropTransform: TestTransform =
    new TestTransform(
      "FPInScala Prop",
      t =>
        t.withBodyMap(
          _.transformCompat {
            case Success(result: Result @nowarn) => resultToTry(result, t)
            case r => r
          }(munitExecutionContext)
        )
    )

  private def resultToTry(result: Result, test: Test): Try[Unit] =
    result match
      case Passed(status, n) =>
        println(s"${test.name}: + OK, property ${status.toString.toLowerCase}, ran $n tests.")
        Success(())
      case Falsified(msg) =>
        Try(fail(msg.string)(test.location))
