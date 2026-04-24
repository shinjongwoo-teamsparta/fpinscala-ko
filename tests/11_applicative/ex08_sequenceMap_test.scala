package ko.ch11

import ko.common.{Gen, PropSuite}
import ko.common.Gen.`**`
import TestHelpers.*

class Ex08Test extends PropSuite:

  private val F: Applicative[Option] = Applicative.optionMonad

  test("Ex08.sequenceMap — 모두 Some")(genStringIntMap): m =>
    val ofa: Map[String, Option[Int]] = m.view.mapValues(Some(_)).toMap
    assertEquals(Ex08.sequenceMap(F)(ofa), Some(m))

  test("Ex08.sequenceMap — 빈 Map")(Gen.unit(())): _ =>
    assertEquals(Ex08.sequenceMap(F)(Map.empty[String, Option[Int]]), Some(Map.empty))

  test("Ex08.sequenceMap — 하나라도 None 이면 None")(genStringIntMap): m =>
    if m.nonEmpty then
      val k = m.keys.head
      val ofa: Map[String, Option[Int]] =
        m.view.mapValues(Some(_)).toMap.updated(k, None)
      assertEquals(Ex08.sequenceMap(F)(ofa), None)
