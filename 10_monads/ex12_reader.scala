package ko.ch10

// ══════════════════════════════════════════════════════════════════
// Exercise 11.20 — Reader monad
//
// Reader[R, A] 는 "환경 R 을 받아 A 를 돌려주는 순수 함수" 에 이름을
// 붙인 것. 읽기 전용 환경을 여러 순수 계산에 주입할 때 쓴다.
//
// opaque type 이므로 내부에서 `R => A` 로 직접 취급할 수 있다. unit 은
// 환경을 무시하고 상수만 돌려주는 Reader, flatMap 은 "같은 r 을 두
// reader 에 흘려보내기".
//
//   unit(a)  ≡  r => a
//   fa.flatMap(f)  ≡  r => f(fa(r))(r)
//
// 타입 파라미터가 두 개인 Reader 를 Monad[F[_]] 의 F 자리에 넣기 위해
// scala 3 의 부분 적용 문법 `Reader[R, _]` 을 사용한다.
//
// 시그니처
//   given readerMonad[R]: Monad[Reader[R, _]]
// ══════════════════════════════════════════════════════════════════

opaque type Reader[R, A] = R => A

object Reader:
  def ask[R]: Reader[R, R] = r => r
  def apply[R, A](f: R => A): Reader[R, A] = f

  extension [R, A](ra: Reader[R, A])
    def run(r: R): A = ra(r)

  given readerMonad[R]: Monad[[x] =>> Reader[R, x]] with
    def unit[A](a: => A): Reader[R, A] = ???
    extension [A](fa: Reader[R, A])
      override def flatMap[B](f: A => Reader[R, B]): Reader[R, B] = ???
