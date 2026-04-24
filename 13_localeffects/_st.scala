package ko.ch13

import scala.reflect.ClassTag

// ══════════════════════════════════════════════════════════════════
// 13장 공용 ADT — ST (State Thread) 모나드 + 가변 참조/배열 래퍼
//
// 아이디어
// --------
// "가변 상태는 그 자체로는 불순하지만, 바깥 세상에서 관찰할 수 없도록
//  **국소적으로만** 쓰면 순수 함수와 구별되지 않는다" — 이 원리를 타입
// 수준에서 강제하는 것이 ST. 상태의 **정체성**을 나타내는 팬텀 타입 S 를
// 모든 참조/배열에 달아 두고, `run` 으로 꺼내려면 S 에 대해 다형인
// 람다여야 한다는 제약을 걸어 내부의 STRef / STArray 가 밖으로 탈출하는
// 것을 컴파일러가 막아 준다.
//
// 책이 이미 정의한 것 — opaque type ST, map / flatMap, apply (by-name
// memo), lift, run (rank-2 polymorphic 람다), STRef 와 STArray 의 뼈대,
// 그리고 동기 부여로 쓰이는 Mutable.quicksort — 은 전부 이 파일에 유지.
// 학습자가 채울 것은 exNN_*.scala 의 `ExNN` object 들.
//
// 주의 — 이름 충돌
// ---------------
// ko.common 이나 다른 챕터의 State 와 혼동하지 말 것. 이 챕터의 ST 는
// `ko.ch13.ST`, STRef 는 `ko.ch13.STRef`, STArray 는 `ko.ch13.STArray`.
// ══════════════════════════════════════════════════════════════════

// ── Mutable: 순수 함수 안에 가둔 "일반적인" 퀵소트 ─────────────────
// 책이 동기 부여용으로 먼저 보여 주는 예시. ST 와 비교하기 위한 기준점.
// 배열이라는 가변 상태를 쓰지만 인자 xs 를 건드리지 않고 결과만 반환하므로
// 호출자 입장에서는 순수 함수다.
object Mutable:
  def quicksort(xs: List[Int]): List[Int] =
    if xs.isEmpty then xs
    else
      val arr = xs.toArray
      def swap(x: Int, y: Int): Unit =
        val tmp = arr(x)
        arr(x) = arr(y)
        arr(y) = tmp

      def partition(l: Int, r: Int, pivot: Int): Int =
        val pivotVal = arr(pivot)
        swap(pivot, r)
        var j = l
        for i <- l until r if arr(i) < pivotVal do
          swap(i, j)
          j += 1
        swap(j, r)
        j

      def qs(l: Int, r: Int): Unit =
        if l < r then
          val pi = partition(l, r, l + (r - l) / 2)
          qs(l, pi - 1)
          qs(pi + 1, r)

      qs(0, arr.length - 1)
      arr.toList

// ── ST 모나드 ─────────────────────────────────────────────────────
// S 는 상태 "토큰" 의 팬텀 타입. 값으로는 아무 의미 없고 타입 시스템에서
// 서로 다른 ST 계산이 같은 상태 스레드에 속해 있는지를 구분해 준다.
opaque type ST[S, A] = S => (A, S)

object ST:
  extension [S, A](self: ST[S, A])
    /** Functor. 책 예제. */
    def map[B](f: A => B): ST[S, B] =
      s =>
        val (a, s1) = self(s)
        (f(a), s1)

    /** Monad. 책 예제. */
    def flatMap[B](f: A => ST[S, B]): ST[S, B] =
      s =>
        val (a, s1) = self(s)
        f(a)(s1)

  /** by-name 생성. 값은 처음 한 번만 평가돼 memo 에 저장된다.
    * 부작용이 있는 `value.size` / `value(i)` 같은 식을 안전하게
    * ST 로 감쌀 때 쓴다. 책 예제. */
  def apply[S, A](a: => A): ST[S, A] =
    lazy val memo = a
    s => (memo, s)

  /** `S => (A, S)` 함수를 그대로 ST 로 들어 올린다. 내부에서 상태를
    * 손으로 쓰고 싶을 때 쓴다 (STRef.write, STArray.write 가 이걸로
    * 구성). 책 예제. */
  def lift[S, A](f: S => (A, S)): ST[S, A] = f

  /** ST 의 탈출구. 전달되는 람다는 **S 에 대해 다형** 이어야 하므로
    * 내부에서 만들어진 STRef[S, ...] / STArray[S, ...] 가 밖으로 새어
    * 나갈 수 없다. 책 예제. */
  def run[A](st: [s] => () => ST[s, A]): A =
    val su: ST[Unit, A] = st[Unit]()
    su(())(0)

// ── STRef: ST 안에서만 읽고 쓸 수 있는 가변 셀 ─────────────────────
final class STRef[S, A] private (private var cell: A):
  def read: ST[S, A] = ST(cell)
  def write(a: => A): ST[S, Unit] = ST.lift[S, Unit]: s =>
    cell = a
    ((), s)

object STRef:
  def apply[S, A](a: A): ST[S, STRef[S, A]] =
    ST(new STRef[S, A](a))

// ── STArray: ST 안에서만 읽고 쓸 수 있는 가변 배열 ─────────────────
// 책 기본 구성. fill / partition / qs / quicksort 는 exercise 파일에서
// 학습자가 채운다.
final class STArray[S, A] private[ch13] (private[ch13] var value: Array[A]):

  def size: ST[S, Int] = ST(value.size)

  /** 주어진 인덱스에 값을 쓴다. */
  def write(i: Int, a: A): ST[S, Unit] = ST.lift[S, Unit]: s =>
    value(i) = a
    ((), s)

  /** 주어진 인덱스의 값을 읽는다. */
  def read(i: Int): ST[S, A] = ST(value(i))

  /** 불변 List 로 얼려 내보낸다. */
  def freeze: ST[S, List[A]] = ST(value.toList)

  /** 두 원소를 교환. swap 은 partition 의 기본 연산이므로 미리 제공한다.
    * 책 예제. */
  def swap(i: Int, j: Int): ST[S, Unit] =
    for
      x <- read(i)
      y <- read(j)
      _ <- write(i, y)
      _ <- write(j, x)
    yield ()

object STArray:
  /** 크기 sz, 초깃값 v 로 채운 배열을 만든다. */
  def apply[S, A: ClassTag](sz: Int, v: A): ST[S, STArray[S, A]] =
    ST(new STArray[S, A](Array.fill(sz)(v)))

  /** List 로부터 배열을 만든다. */
  def fromList[S, A: ClassTag](xs: List[A]): ST[S, STArray[S, A]] =
    ST(new STArray[S, A](xs.toArray))
