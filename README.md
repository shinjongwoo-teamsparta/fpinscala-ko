# fpinscala (한국어 학습본)

『Functional Programming in Scala, 2nd edition』의 exercise를 **문제 한 개 = 단일 `.scala` 파일** 단위로 재구성한 학습용 복제본. sbt 없이 [scala-cli](https://scala-cli.virtuslab.org/) 만으로 개별 문제를 즉시 실행·채점할 수 있도록 되어 있다.

원본 sbt 프로젝트는 [fpinscala/fpinscala](https://github.com/fpinscala/fpinscala)(`second-edition` 브랜치)에 있으며, 이 리포지토리는 그 exercise 부분만 한국어로 가공한 별개 프로젝트다.

## 요구사항

- `scala-cli` — 채점 엔진. (`cs install scala-cli` 또는 Homebrew.)
- `uv` — 선택. 최상위 [`fp`](fp) 래퍼를 쓰려면 필요 (Typer 기반, PEP 723 인라인 메타데이터로 첫 실행 시 의존성 자동 설치). 없어도 `scala-cli` 직접 호출은 문제 없음.

## 디렉토리 구조

```
.
├── README.md
├── common/                  공통 테스트 인프라 (Gen, Prop, PropSuite 등)
│   ├── State.scala          RNG + State 최소 이식
│   ├── Gen.scala            속성 기반 테스트용 Gen/Prop/SGen (Chapter 8)
│   ├── PropSuite.scala      Prop을 munit과 연결해 주는 베이스 클래스
│   └── Common.scala         공통 Gen, 값 (theFirst21FibonacciNumbers 등)
├── 01_gettingstarted/          문제 파일만 (학습자가 여는 디렉토리)
│   ├── ex01_fib.scala
│   ├── ex02_isSorted.scala
│   ├── ex03_curry.scala
│   ├── ex04_uncurry.scala
│   └── ex05_compose.scala
└── tests/                      채점 코드 (인프라, 평소엔 열 일 없음)
    └── 01_gettingstarted/
        ├── project.scala            ← scala 버전·dep·using-file 중앙 선언
        ├── ex01_fib_test.scala
        ├── ex02_isSorted_test.scala
        ├── ex03_curry_test.scala
        ├── ex04_uncurry_test.scala
        └── ex05_compose_test.scala
```

**파일 규약**

- `NN_챕터/exNN_이름.scala` — 한글 주석으로 된 문제 정의 + `object ExNN` (혹은 ADT 위 `extension`) stub. `package ko.chNN` 외에는 아무 directive/공통 import 없이 풀이에 필요한 것만.
- `NN_챕터/_*.scala` — 챕터 내에서 여러 문제가 공유하는 ADT·예제 코드(예: `_list.scala`, `_tree.scala`). 언더스코어 prefix 로 구분.
- `tests/NN_챕터/exNN_이름_test.scala` — `class ExNNTest extends PropSuite` 채점 코드. `package ko.chNN` 선언만 하고, scala 버전·의존성·`using file` 는 같은 디렉토리 [`project.scala`](tests/01_gettingstarted/project.scala) 에 몰아둔다.
- `tests/NN_챕터/_*.scala` — 테스트 디렉토리 내 헬퍼(예: `_helpers.scala` 의 변환기, `genXxx` 들). 디렉토리 실행 시 scala-cli 가 자동 포함하고, 단일 파일 실행(`./fp t tail` 등)은 [`fp`](fp) 래퍼가 `project.scala` 와 함께 인근 `_*.scala` 를 묶어 전달한다.

## 실행 방법

[`fp`](fp) 래퍼 하나로 채점과 진행 관리를 모두 처리한다. 내부적으로 `scala-cli test`를 부르고, 진행 상태는 `.progress.json` 에 기록한다. `uv`가 설치돼 있으면 처음 실행 시 Typer 의존성이 자동으로 설치된다.

리포지토리 루트에 `.envrc` 가 있어, [direnv](https://direnv.net/) 를 쓴다면 `direnv allow` 한 번으로 `fp` 를 `PATH` 에 올려 어디서든 `fp t` 로 부를 수 있다. 없으면 `./fp` 로 호출한다.

### 채점

```bash
./fp t              # 모든 챕터 채점
./fp t 01           # 01장 전체
./fp t fib          # 모든 챕터에서 이름에 'fib' 들어간 테스트
./fp t 01 fib       # 01장 내 'fib' 테스트
./fp t -w fib       # 'fib' 테스트 watch 모드 (파일 변경 시 자동 재실행)
./fp t ls           # 테스트 파일 목록
./fp t ls 01        # 01장만
./fp -h             # 도움말
./fp --install-completion   # 쉘 자동완성 설치
```

### 진행 관리

```bash
./fp done                       # cwd 챕터의 첫 미완료를 완료 처리
./fp next [챕터]                # 첫 미완료 문제를 code -r 로 열기
./fp status [챕터]              # 진행 현황 (생략 시 전체)
./fp undo 챕터/exNN_이름.scala  # 완료 취소
```

래퍼 없이 `scala-cli`를 직접 호출해도 같다:

```bash
scala-cli test tests/01_gettingstarted/ex01_fib_test.scala   # 개별
scala-cli test tests/01_gettingstarted                       # 챕터
scala-cli test tests                                         # 전체
scala-cli test tests/01_gettingstarted --test-only 'ko.ch01.Ex01Test'
```

`???` 가 남아 있으면 `NotImplementedError` → fail.
구현을 채우고 다시 돌리면 pass.

## 테스트 스타일

책의 Chapter 8에서 직접 구축하는 `Gen`/`Prop` 속성 기반(property-based) 테스트를 그대로 이식했다. 각 테스트 케이스는 지정된 `Gen[A]` 로부터 **exhaustive enumeration + 100회 random sample** 을 돌리며, 단위 테스트보다 더 강한 조건을 검증한다. 출력의 `property proven` 은 도메인을 전부 소진했음을, `property unfalsified` 는 유한한 반례가 발견되지 않았음을 뜻한다.

## 정답은 어디에?

이 리포지토리는 학습용 `???` stub만 둔다. 정답 구현은 원본 sbt 트리에 있다:

- [fpinscala/fpinscala · `src/main/scala/fpinscala/answers/gettingstarted/GettingStarted.scala`](https://github.com/fpinscala/fpinscala/blob/second-edition/src/main/scala/fpinscala/answers/gettingstarted/GettingStarted.scala)
- [fpinscala/fpinscala · `src/main/scala/fpinscala/answers/`](https://github.com/fpinscala/fpinscala/tree/second-edition/src/main/scala/fpinscala/answers) — 전 챕터 정답

막힐 때만 열어보길 권한다.

## 포팅 상태

| 챕터 | 디렉토리 | 상태 |
|---|---|---|
| 2. Getting Started | `01_gettingstarted/` | ✅ 5 |
| 3. Functional data structures | `02_datastructures/` | ✅ 27 |
| 4. Handling errors without exceptions | `03_errorhandling/` | ✅ 8 |
| 5. Strictness and laziness | `04_laziness/` | ✅ 24 |
| 6. Purely functional state | `05_state/` | ✅ 10 |
| 7. Purely functional parallelism | `06_parallelism/` | ✅ 9 |
| 8. Property-based testing | `07_testing/` | ✅ 11 |
| 9. Parser combinators | `08_parsing/` | ✅ 8 |
| 10. Monoids | `09_monoids/` | ✅ 19 |
| 11. Monads | `10_monads/` | ✅ 12 |
| 12. Applicative and traversable functors | `11_applicative/` | ✅ 18 |
| 13. External effects and I/O | `12_iomonad/` | ✅ 4 |
| 14. Local effects and mutable state | `13_localeffects/` | ✅ 3 |
| 15. Stream processing and incremental I/O | `14_streamingio/` | ✅ 7 |

챕터별 숫자는 학습자가 풀어야 할 **exercise 파일 수**(책의 N.M 중 코드 풀이형만). 2판에서 증명/설명형으로 빠진 번호나 다른 챕터 미포팅 ADT 의존으로 보류된 exercise는 해당 챕터 README/주석에 명시.

## 라이선스 및 출처

원본 `fpinscala/fpinscala` 리포지토리는 MIT 라이선스로 배포된다. 이 학습본은 원본의 exercise 구조를 참고하되 `???` stub 과 한국어 주석만 담고 있으며, 정답 코드는 포함하지 않는다. 원본 저자: Paul Chiusano, Rúnar Bjarnason.
