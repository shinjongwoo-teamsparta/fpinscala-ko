package ko.ch09

import java.util.concurrent.{Callable, CountDownLatch, ExecutorService}
import java.util.concurrent.atomic.AtomicReference

// ══════════════════════════════════════════════════════════════════
// 7장(병렬성)에서 만든 Non-blocking Par 라이브러리의 축소 이식.
//
// 10.8 (parFoldMap / par) 에서 monoid 를 Par 로 들어올리는 예제 때문에
// 본 챕터 내부에서 Par 타입이 필요하다. 원본 라이브러리가 아직 ko/ 로
// 포팅되지 않은 관계로, 이 파일에서 자립적으로 최소 API 를 둔다.
// 학습 관점에서는 "이런 Par 가 이미 7장에서 만들어져 있다" 는 블랙박스
// 로 취급하면 된다.
// ══════════════════════════════════════════════════════════════════

opaque type Future[+A] = (A => Unit) => Unit

opaque type Par[+A] = ExecutorService => Future[A]

object Par:

  def unit[A](a: A): Par[A] =
    es => cb => cb(a)

  def delay[A](a: => A): Par[A] =
    es => cb => cb(a)

  def fork[A](a: => Par[A]): Par[A] =
    es => cb => eval(es)(a(es)(cb))

  def eval(es: ExecutorService)(r: => Unit): Unit =
    es.submit(new Callable[Unit] { def call = r })

  def lazyUnit[A](a: => A): Par[A] =
    fork(unit(a))

  def asyncF[A, B](f: A => B): A => Par[B] =
    a => lazyUnit(f(a))

  extension [A](p: Par[A])
    def run(es: ExecutorService): A =
      val ref = new AtomicReference[A]
      val latch = new CountDownLatch(1)
      p(es) { a => ref.set(a); latch.countDown() }
      latch.await()
      ref.get

    def map[B](f: A => B): Par[B] =
      es => cb => p(es)(a => eval(es)(cb(f(a))))

    def map2[B, C](p2: Par[B])(f: (A, B) => C): Par[C] =
      es =>
        cb =>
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

    def flatMap[B](f: A => Par[B]): Par[B] =
      fork(es => cb => p(es)(a => f(a)(es)(cb)))

  def sequenceBalanced[A](as: IndexedSeq[Par[A]]): Par[IndexedSeq[A]] = fork:
    if as.isEmpty then unit(Vector.empty)
    else if as.length == 1 then as.head.map(a => Vector(a))
    else
      val (l, r) = as.splitAt(as.length / 2)
      sequenceBalanced(l).map2(sequenceBalanced(r))(_ ++ _)

  def parMap[A, B](as: IndexedSeq[A])(f: A => B): Par[IndexedSeq[B]] =
    sequenceBalanced(as.map(asyncF(f)))

end Par

// ── Actor: map2 구현에 필요한 단일 스레드 소유권 이동용 메일박스 ──────
//
// 원본 fpinscala.exercises.parallelism.Actor 를 ko.ch09 내부 자립을 위해
// 간소 이식. non-blocking Par 의 map2 가 두 입력의 결과를 안전하게
// 합치기 위한 기반으로만 쓰인다.
private object Actor:
  def apply[A](es: ExecutorService)(handler: A => Unit): Actor[A] =
    new Actor[A](es, handler)

private final class Actor[A](es: ExecutorService, handler: A => Unit):
  import java.util.concurrent.atomic.AtomicReference
  private val tail = new AtomicReference(new Node[A]())
  private val suspended = new AtomicReference(1)
  private val head = new AtomicReference(tail.get)

  def !(a: A): Unit =
    val n = new Node(a)
    head.getAndSet(n).lazySet(n)
    trySchedule()

  private def trySchedule(): Unit =
    if suspended.compareAndSet(1, 0) then schedule()

  private def schedule(): Unit =
    Par.eval(es)(act())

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

  @annotation.tailrec
  private def batchHandle(t: Node[A], i: Int): Node[A] =
    val n = t.get
    if n ne null then
      handler(n.a)
      if i > 0 then batchHandle(n, i - 1) else n
    else t

private final class Node[A](var a: A = null.asInstanceOf[A])
    extends java.util.concurrent.atomic.AtomicReference[Node[A]]
