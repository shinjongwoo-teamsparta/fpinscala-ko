package ko.ch05

// ══════════════════════════════════════════════════════════════════
// 05장 공용 ADT: 상태 변환기 State[S, +A]
//
// State 는 "상태 S 를 받아 결과 A 와 다음 상태 S 를 내놓는 함수" 를
// 추상화한 opaque type. RNG 의 Rand[A] 를 상태 타입 S 에 대해 일반화한
// 것이라고 봐도 된다.
//
// 책이 이미 정의한 것 — opaque type 선언, run 접근자, apply 스마트
// 생성자 — 은 여기 남긴다. map/map2/flatMap, unit, sequence, traverse,
// get, set, modify 같은 콤비네이터들은 exNN_*.scala 에서 학습자가 채운다.
//
// 주의: 이 State 는 `ko.ch05.State`. ko.common.State 와 패키지로 분리돼
// 있으므로 이름이 겹쳐도 괜찮다.
// ══════════════════════════════════════════════════════════════════

opaque type State[S, +A] = S => (A, S)

object State:
  extension [S, A](underlying: State[S, A])
    /** 초기 상태를 실제로 넣어 (결과, 다음 상태) 를 꺼낸다. 책 예제. */
    def run(s: S): (A, S) = underlying(s)

  /** 스마트 생성자. opaque type 바깥에서 함수를 State 로 승격시키는
    * 유일한 입구. 책 예제. */
  def apply[S, A](f: S => (A, S)): State[S, A] = f
