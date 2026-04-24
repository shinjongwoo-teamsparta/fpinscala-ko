package ko.ch04

import ko.common.*
import ko.common.Common as C

// 테스트에서 공통으로 쓰는 변환기와 Gen 들.
// * scala 표준 LazyList ↔ ko.ch04.LazyList 변환
// * scala 표준 List ↔ ko.ch04 LazyList 변환
// * 챕터 내 LazyList 를 담은 Gen
//
// ※ scala.LazyList 는 이름이 겹치므로 SLazyList 로 별칭해서 들고 쓴다.
object TestHelpers:

  // scala 표준 LazyList/List/Nil 을 S* 로 별칭해서 ko.ch04.LazyList 와 공존시킨다.
  type SLazyList[+A] = scala.LazyList[A]
  val SLazyList: scala.LazyList.type = scala.LazyList

  type SList[+A] = scala.collection.immutable.List[A]
  val SList: scala.collection.immutable.List.type = scala.collection.immutable.List
  val SNil: scala.collection.immutable.Nil.type = scala.collection.immutable.Nil

  // ── LazyList 변환 ──────────────────────────────────────────────
  // scala.LazyList 는 지연 평가이므로 여기서 강제로 돌려 버리지 말 것.
  // head 와 tail 을 by-name 으로 넘긴다.
  def sLazyListToLazyList[A](s: SLazyList[A]): LazyList[A] =
    if s.isEmpty then LazyList.empty
    else LazyList.cons(s.head, sLazyListToLazyList(s.tail))

  def lazyListToSList[A](l: LazyList[A]): SList[A] = l match
    case LazyList.Empty      => SList.empty
    case LazyList.Cons(h, t) => h() +: lazyListToSList(t())

  def sListToLazyList[A](s: SList[A]): LazyList[A] = s match
    case SNil      => LazyList.empty
    case h :: tail => LazyList.cons(h, sListToLazyList(tail))

  // ── Gen ────────────────────────────────────────────────────────
  // common.genIntLazyList 는 scala.LazyList 기반이므로 변환기를 얹는다.
  val genIntLazyList: Gen[LazyList[Int]] = C.genIntLazyList.map(sLazyListToLazyList)

  val genIntList: Gen[SList[Int]] = C.genIntList

  val genSmallInt: Gen[Int] = Gen.choose(0, 10)
  val genMidInt: Gen[Int] = Gen.choose(0, 100)
