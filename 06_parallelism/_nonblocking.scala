package ko.ch06

import java.util.concurrent.{Callable, CountDownLatch, ExecutorService}
import java.util.concurrent.atomic.{AtomicInteger, AtomicReference}
import scala.annotation.tailrec

// ══════════════════════════════════════════════════════════════════
// 06장 공용 ADT: 논블로킹 병렬 계산 (Non-blocking Par)
//
// 책 Chapter 7 후반부에서 도입하는 "콜백 기반 Future" 위에 세워진 Par.
//   Future[A] = (A => Unit) => Unit          // 결과가 준비되면 cb 호출
//   Par[A]    = ExecutorService => Future[A]  // executor 받아 Future 반환
//
// 이 파일은 책이 학습자가 `flatMap`/`choice*`/`join` 계열 연습문제를
// 풀기 직전까지 이미 보여 준 코드 (unit, fork, run, map, map2, flatMap,
// asyncF, sequence, parMap, choice 등)를 모두 담고 있어서, 각 ex 파일은
// 이들을 자유로이 import 해서 쓸 수 있다.
//
// 학습자가 구현해야 하는 부분 — choiceN, choiceViaChoiceN, choiceMap,
// chooser, choiceViaFlatMap, choiceNViaFlatMap, join, joinViaFlatMap,
// flatMapViaJoin — 은 ex01..ex09 파일에서 companion extension 으로
// 채워 넣는다.
//
// 이름 충돌 주의: ko.common 에는 Par 가 없으므로 이 파일의
// ko.ch06.Par 는 독립적이다. java.util.concurrent.Future 와도 이름이
// 겹치지 않도록 여기서는 `Future` 를 opaque type 으로만 정의한다.
// ══════════════════════════════════════════════════════════════════

object Nonblocking:

  // 학습자가 각 exercise 파일에서 `es => cb => …` 로 콜백을 직접
  // 체이닝할 수 있어야 하므로 여기서는 opaque 대신 투명한 type alias 로
  // 둔다 (원본 fpinscala 도 학습 단계에서는 이 수준까지 노출시킨다).

  /** 결과가 준비되면 콜백을 한 번 호출하는 값. 블로킹 없이 체이닝 가능. */
  type Future[+A] = (A => Unit) => Unit

  /** ExecutorService 위에서 돌릴 수 있는 논블로킹 병렬 계산. */
  type Par[+A] = ExecutorService => Future[A]

  object Par:

    // ── 기본 생성자 ─────────────────────────────────────────────────

    /** 상수 값 Par. executor 를 건드리지 않고 즉시 콜백을 부른다. */
    def unit[A](a: A): Par[A] =
      es => cb => cb(a)

    /** `unit` 의 비엄격 버전. a 는 콜백 시점에 평가된다. */
    def delay[A](a: => A): Par[A] =
      es => cb => cb(a)

    /** 평가를 executor 의 새 논리 스레드로 미룬다. */
    def fork[A](a: => Par[A]): Par[A] =
      es => cb => eval(es)(a(es)(cb))

    /** 비즉시 unit. 자주 쓰는 관용구 `fork(unit(a))`. */
    def lazyUnit[A](a: => A): Par[A] =
      fork(unit(a))

    /** CPS API 를 Par 로 감싸는 헬퍼. (13장에서 활용.) */
    def async[A](f: (A => Unit) => Unit): Par[A] =
      es => cb => f(cb)

    /** executor 위에 블록 하나를 Callable 로 던진다. */
    def eval(es: ExecutorService)(r: => Unit): Unit =
      es.submit(new Callable[Unit] { def call = r })
      ()

    // ── 실행 ────────────────────────────────────────────────────────

    extension [A](p: Par[A])
      /** latch 로 한 번만 블로킹해서 결과를 뽑아낸다. Par 의 유일한 blocking API. */
      def run(es: ExecutorService): A =
        val ref = new AtomicReference[A]
        val latch = new CountDownLatch(1)
        p(es) { a => ref.set(a); latch.countDown() }
        latch.await()
        ref.get

      /** 두 Par 를 병렬로 돌려 결과를 f 로 합친다. Actor 로 경쟁 조건 회피. */
      def map2[B, C](p2: Par[B])(f: (A, B) => C): Par[C] =
        es => cb =>
          var ar: Option[A] = None
          var br: Option[B] = None
          val combiner = Actor[Either[A, B]](es):
            case Left(a) =>
              if br.isDefined then eval(es)(cb(f(a, br.get)))
              else ar = Some(a)
            case Right(b) =>
              if ar.isDefined then eval(es)(cb(f(ar.get, b)))
              else br = Some(b)
          p(es)(a => combiner ! Left(a))
          p2(es)(b => combiner ! Right(b))

      def map[B](f: A => B): Par[B] =
        es => cb => p(es)(a => eval(es)(cb(f(a))))

      def flatMap[B](f: A => Par[B]): Par[B] =
        // fork 는 엄밀히 필요하진 않지만, flatMap 을 깊게 쌓을 때 스택 안전성을
        // 확보해 준다 (4부에서 이 성질을 이용한다).
        fork(es => cb => p(es)(a => f(a)(es)(cb)))

      def zip[B](b: Par[B]): Par[(A, B)] = p.map2(b)((_, _))

    // ── 파생 콤비네이터 ─────────────────────────────────────────────

    def asyncF[A, B](f: A => B): A => Par[B] =
      a => lazyUnit(f(a))

    def sequenceBalanced[A](as: IndexedSeq[Par[A]]): Par[IndexedSeq[A]] = fork:
      if as.isEmpty then unit(Vector.empty)
      else if as.length == 1 then as.head.map(a => Vector(a))
      else
        val (l, r) = as.splitAt(as.length / 2)
        sequenceBalanced(l).map2(sequenceBalanced(r))(_ ++ _)

    def sequence[A](as: List[Par[A]]): Par[List[A]] =
      sequenceBalanced(as.toIndexedSeq).map(_.toList)

    def parMap[A, B](as: List[A])(f: A => B): Par[List[B]] =
      sequence(as.map(asyncF(f)))

    def parMap[A, B](as: IndexedSeq[A])(f: A => B): Par[IndexedSeq[B]] =
      sequenceBalanced(as.map(asyncF(f)))

    /**
     * Boolean Par 값에 따라 두 Par 중 하나를 선택. 책이 먼저 예제로
     * 보여주는 `choice` — 이후 exercise 들은 이걸 더 일반화한다.
     */
    def choice[A](cond: Par[Boolean])(t: Par[A], f: Par[A]): Par[A] =
      es => cb => cond(es): b =>
        if b then eval(es)(t(es)(cb))
        else eval(es)(f(es)(cb))

  end Par

  // ══════════════════════════════════════════════════════════════════
  // Actor — MPSC 큐 기반 논블로킹 액터. map2 가 두 병렬 결과를 안전하게
  // 수집하려고 쓴다. scalaz 에서 가져온 구현을 Scala 3 로 포팅.
  // 학습자는 내부 구현을 들여다볼 필요 없다.
  // ══════════════════════════════════════════════════════════════════

  private final class Actor[A](executor: ExecutorService)(
      handler: A => Unit,
      onError: Throwable => Unit = throw _
  ):
    private val tail = new AtomicReference(new Node[A]())
    private val suspended = new AtomicInteger(1)
    private val head = new AtomicReference(tail.get)

    infix def !(a: A): Unit =
      val n = new Node(a)
      head.getAndSet(n).lazySet(n)
      trySchedule()

    private def trySchedule(): Unit =
      if suspended.compareAndSet(1, 0) then schedule()

    private def schedule(): Unit =
      executor.submit(new Callable[Unit] { def call = act() })
      ()

    private def act(): Unit =
      val t = tail.get
      val n = batchHandle(t, 1024)
      if n ne t then
        n.a = null.asInstanceOf[A]
        tail.lazySet(n)
        schedule()
      else
        suspended.set(1)
        if n.get ne null then trySchedule()

    @tailrec
    private def batchHandle(t: Node[A], i: Int): Node[A] =
      val n = t.get
      if n ne null then
        try handler(n.a)
        catch case ex: Throwable => onError(ex)
        if i > 0 then batchHandle(n, i - 1) else n
      else t

  private object Actor:
    def apply[A](executor: ExecutorService)(handler: A => Unit): Actor[A] =
      new Actor[A](executor)(handler)

  private class Node[A](var a: A = null.asInstanceOf[A]) extends AtomicReference[Node[A]]
