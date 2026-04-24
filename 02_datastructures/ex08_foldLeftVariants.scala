package ko.ch02

// ══════════════════════════════════════════════════════════════════
// Exercise 3.10 — sum / product / length (via foldLeft)
//
// ex07 의 foldLeft 위에 이 세 함수를 정의해 본다. 스택 소비가 상수라는
// 점을 제외하면 foldRight 로도 동등하게 표현 가능.
//
// 시그니처
//   def sumViaFoldLeft(ns: List[Int]): Int
//   def productViaFoldLeft(ns: List[Double]): Double
//   def lengthViaFoldLeft[A](l: List[A]): Int
// ══════════════════════════════════════════════════════════════════

object Ex08:
  import List.*
  def sumViaFoldLeft(ns: List[Int]): Int = 
    List.foldLeft(ns,0,(x,acc)=>acc+x)
  def productViaFoldLeft(ns: List[Double]): Double =
    List.foldLeft(ns,1,(x,acc)=>acc*x)
  def lengthViaFoldLeft[A](l: List[A]): Int = 
    List.foldLeft(l,0,(_,acc)=>acc+1)
