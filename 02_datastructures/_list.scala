package ko.ch02

// ══════════════════════════════════════════════════════════════════
// 02장 공용 ADT: 연결 리스트 (Cons list)
//
// 각 exercise 파일(ex01, ex02, ...)은 이 enum을 전제로 새로운 함수
// 하나씩을 `object ExNN` 아래에 정의한다. 책의 companion object 패턴을
// 각 exercise 단위로 쪼개어 한 파일 = 한 문제가 유지되게 만든 것.
//
// 아래 companion의 apply/sum/product/append/foldRight 는 책이 해당 시점
// 이전에 이미 소개한 "예제 코드"로, 학습자가 exercise에서 자유로이
// 호출해도 된다.
// ══════════════════════════════════════════════════════════════════

enum List[+A]:
  /** 빈 리스트. */
  case Nil

  /** head 원소와 뒤따르는 tail로 구성된 비어 있지 않은 리스트. */
  case Cons(head: A, tail: List[A])

object List:
  def apply[A](as: A*): List[A] =
    if as.isEmpty then Nil
    else Cons(as.head, apply(as.tail*))

  def sum(ints: List[Int]): Int = ints match
    case Nil         => 0
    case Cons(x, xs) => x + sum(xs)

  def product(ds: List[Double]): Double = ds match
    case Nil          => 1.0
    case Cons(0.0, _) => 0.0
    case Cons(x, xs)  => x * product(xs)

  def append[A](a1: List[A], a2: List[A]): List[A] = a1 match
    case Nil        => a2
    case Cons(h, t) => Cons(h, append(t, a2))

  // foldRight 는 책이 예제로 제공한 형태. 이후 exercise에서 이 위에
  // 파생 함수들을 구축한다.
  def foldRight[A, B](as: List[A], acc: B, f: (A, B) => B): B = as match
    case Nil         => acc
    case Cons(x, xs) => f(x, foldRight(xs, acc, f))
    
  def foldLeft[A, B](as: List[A], acc: B, f: (A, B) => B): B = as match
    case Nil => acc
    case Cons(x, xs) => foldLeft(xs, f(x,acc), f)
  
