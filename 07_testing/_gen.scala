package ko.ch07

import ko.common.{RNG, State}

// ══════════════════════════════════════════════════════════════════
// 07장 (책의 8장) 공용 ADT: Gen
//
// 이 챕터의 주제는 **속성 기반 테스트 라이브러리를 직접 설계**하는 것.
// Chapter 6 에서 만든 State/RNG 위에 Gen, Prop, SGen 을 하나씩 쌓는다.
//
//   opaque type Gen[+A] = State[RNG, A]
//
// 즉, Gen 이란 "RNG 를 받아 값과 다음 RNG 를 돌려주는 순수 함수"다.
// State 연산(map / map2 / flatMap / sequence) 을 그대로 상속받는다.
//
// 주의 — 이름 충돌
// ---------------
// ko.common 에도 `Gen` 이 있다(이것은 우리 채점 인프라용, 다른 챕터
// 테스트가 돌아가도록 exhaustive + 랜덤 검색을 모두 지원하는 고급판).
// 본 챕터가 만드는 `ko.ch07.Gen` 은 책의 **basic 버전** — State[RNG, A]
// 하나로 끝나는 단순한 쪽이다. 패키지가 달라 이름이 겹쳐도 충돌하지
// 않는다. 테스트 파일에서는 `ko.ch07.Gen as LGen` 처럼 alias 를 쓰거나
// 정규화 경로로 접근해 혼동을 줄인다.
//
// 학습자가 채워야 하는 함수는 exNN_*.scala 에서 companion object 를
// 통해 추가한다. 본 파일은 opaque type 선언 + 학습자가 뒤에서 다시
// 찾아 쓸 next / apply 헬퍼만 제공한다.
// ══════════════════════════════════════════════════════════════════

opaque type Gen[+A] = State[RNG, A]

object Gen:
  /** State 를 그대로 Gen 으로 포장. opaque type 바깥에서 Gen 을 만드는
   *  유일한 공식 입구.
   */
  def apply[A](s: State[RNG, A]): Gen[A] = s

  extension [A](self: Gen[A])
    /** RNG 로부터 (a, 다음 RNG) 한 스텝을 뽑는다.
     *
     * State.run 과 역할이 같지만, opaque 바깥에서 혼동 없이 접근할 수
     * 있도록 이름을 달리했다. 테스트 파일은 이 이름을 통해 학습자
     * 구현을 표본화(sample)한다.
     */
    def next(rng: RNG): (A, RNG) = self.run(rng)

    /** Gen 을 내부 State 로 꺼낸다. opaque type 바깥에서 State 콤비네이터
     *  (State.flatMap, State.sequence 등) 를 재사용할 때 쓴다.
     *
     * 예)
     *   Gen(g.asState.flatMap(a => f(a).asState))  // Gen.flatMap 스케치
     *   Gen(State.sequence(List.fill(n)(g.asState)))  // listOfN 스케치
     */
    def asState: State[RNG, A] = self
