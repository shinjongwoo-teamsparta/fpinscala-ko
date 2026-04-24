#!/usr/bin/env -S uv run --quiet --script
# /// script
# requires-python = ">=3.12"
# dependencies = ["typer>=0.12"]
# ///
"""fpinscala 한국어 학습 CLI — 진행 관리 + 채점.

진행 관리:
  fp done            현재 챕터의 첫 미완료를 완료 처리 (cwd로 챕터 감지)
  fp done -y         확인 프롬프트 없이 바로 완료 처리
  fp next [챕터]     첫 미완료 문제 열기 (code -r)
  fp status [챕터]   진행 현황
  fp undo <문제>     완료 취소
  fp loop            루프: 열기 → 테스트 → (통과 시 자동 완료+다음)
  fp loop -w         watch 모드 루프 (Ctrl+C 후 Enter로 진행)

채점:
  fp t               전체 테스트
  fp t 01            01장 전체
  fp t fib           이름에 'fib' 들어간 테스트 전부
  fp t 01 fib        01장 내 'fib' 테스트
  fp t -w fib        watch 모드 (파일 변경 시 자동 재실행)
  fp t ls [챕터]     테스트 파일 목록

쉘 자동완성 설치:
  fp --install-completion
"""

from __future__ import annotations

import json
import re
import subprocess
from dataclasses import dataclass
from pathlib import Path
from typing import Annotated, Optional

import typer

KO_DIR = Path(__file__).resolve().parent
TESTS_DIR = KO_DIR / "tests"
PROGRESS_FILE = KO_DIR / ".progress.json"
CHAPTER_PATTERN = re.compile(r"^\d{2}_[a-z]+$")
PROBLEM_PATTERN = re.compile(r"^ex\d+_.+\.scala$")

app = typer.Typer(
    no_args_is_help=True,
    add_completion=True,
    help=__doc__,
    context_settings={"help_option_names": ["-h", "--help"]},
)


# ─────────────────────────────────────────────────────────────
# 진행 관리
# ─────────────────────────────────────────────────────────────

@dataclass(frozen=True)
class Problem:
    chapter: str
    filename: str
    path: Path

    @property
    def rel(self) -> str:
        return f"{self.chapter}/{self.filename}"


def load_completed() -> set[str]:
    if not PROGRESS_FILE.exists():
        return set()
    data = json.loads(PROGRESS_FILE.read_text())
    return set(data.get("completed", []))


def save_completed(completed: set[str]) -> None:
    payload = {"completed": sorted(completed)}
    PROGRESS_FILE.write_text(json.dumps(payload, indent=2, ensure_ascii=False) + "\n")


def list_chapters() -> list[str]:
    return sorted(
        p.name for p in KO_DIR.iterdir()
        if p.is_dir() and CHAPTER_PATTERN.match(p.name)
    )


def list_problems(chapter: str) -> list[Problem]:
    chapter_dir = KO_DIR / chapter
    if not chapter_dir.is_dir():
        return []
    return [
        Problem(chapter=chapter, filename=f.name, path=f)
        for f in sorted(chapter_dir.iterdir())
        if PROBLEM_PATTERN.match(f.name)
    ]


def all_problems() -> list[Problem]:
    out: list[Problem] = []
    for ch in list_chapters():
        out.extend(list_problems(ch))
    return out


def detect_chapter_from_cwd() -> str | None:
    try:
        rel = Path.cwd().resolve().relative_to(KO_DIR)
    except ValueError:
        return None
    if not rel.parts:
        return None
    first = rel.parts[0]
    return first if CHAPTER_PATTERN.match(first) else None


def first_incomplete(chapter: str | None) -> Problem | None:
    completed = load_completed()
    pool = list_problems(chapter) if chapter else all_problems()
    return next((p for p in pool if p.rel not in completed), None)


def pick_incomplete(chapter: str | None) -> Problem | None:
    completed = load_completed()
    pool = list_problems(chapter) if chapter else all_problems()
    remaining = [p for p in pool if p.rel not in completed]
    if not remaining:
        typer.echo("미완료 문제가 없습니다.")
        return None
    typer.echo("미완료 목록:")
    for i, p in enumerate(remaining, 1):
        typer.echo(f"  {i:>3}. {p.rel}")
    choice = typer.prompt("번호 선택 (취소: 0)", type=int, default=0)
    if not (1 <= choice <= len(remaining)):
        return None
    return remaining[choice - 1]


@app.command()
def done(
    yes: Annotated[
        bool,
        typer.Option("--yes", "-y", help="확인 프롬프트 없이 바로 완료 처리."),
    ] = False,
) -> None:
    """현재 챕터의 첫 미완료를 완료 처리. 아니라고 답하면 목록에서 선택."""
    chapter = detect_chapter_from_cwd()
    candidate = first_incomplete(chapter)
    if candidate is None:
        scope = chapter or "전체"
        typer.echo(f"{scope}에 미완료 문제가 없습니다. 🎉")
        raise typer.Exit()

    typer.echo(f"완료 처리할 문제: {candidate.rel}")

    if yes:
        target: Problem | None = candidate
    else:
        ans = typer.prompt("맞습니까? [Y/n/l=목록]", default="Y").strip().lower()
        if ans in ("", "y", "yes"):
            target = candidate
        elif ans in ("l", "list"):
            target = pick_incomplete(chapter)
        elif ans in ("n", "no"):
            target = None
        else:
            typer.echo(f"알 수 없는 입력: {ans!r}")
            raise typer.Exit(code=1)

    if target is None:
        typer.echo("취소되었습니다.")
        raise typer.Exit()

    completed = load_completed()
    completed.add(target.rel)
    save_completed(completed)
    typer.echo(f"✓ 완료: {target.rel}")

    nxt = first_incomplete(chapter)
    if nxt:
        typer.echo(f"다음 문제: {nxt.rel}  (fp next로 열기)")
    else:
        scope = chapter or "전체"
        typer.echo(f"🎉 {scope} 모두 완료!")


@app.command("next")
def next_cmd(
    chapter: str = typer.Argument(
        None, help="챕터 이름 (예: 02_datastructures). 생략 시 cwd로 자동 감지."
    ),
) -> None:
    """첫 미완료 문제를 엽니다 (code -r)."""
    chapter = chapter or detect_chapter_from_cwd()
    target = first_incomplete(chapter)
    if target is None:
        scope = chapter or "전체"
        typer.echo(f"{scope}에 미완료 문제가 없습니다. 🎉")
        raise typer.Exit()
    typer.echo(f"열기: {target.rel}")
    subprocess.run(["code", "-r", str(target.path)], check=False)


@app.command()
def status(
    chapter: str = typer.Argument(None, help="챕터 이름. 생략 시 전체."),
) -> None:
    """진행 현황을 출력합니다."""
    completed = load_completed()
    chapters = [chapter] if chapter else list_chapters()
    for ch in chapters:
        problems = list_problems(ch)
        if not problems:
            continue
        done_count = sum(1 for p in problems if p.rel in completed)
        typer.echo(f"\n[{ch}] {done_count}/{len(problems)}")
        for p in problems:
            mark = "✓" if p.rel in completed else " "
            typer.echo(f"  [{mark}] {p.filename}")


@app.command()
def undo(
    problem: str = typer.Argument(..., help="'챕터/파일' 또는 파일명 (모호하면 챕터 포함)"),
) -> None:
    """완료 처리를 취소합니다."""
    completed = load_completed()
    matches = [c for c in completed if c == problem or c.endswith("/" + problem)]
    if not matches:
        typer.echo(f"완료 목록에 없습니다: {problem}")
        raise typer.Exit(code=1)
    if len(matches) > 1:
        typer.echo("여러 항목과 일치합니다. 챕터를 포함해 다시 지정하세요:")
        for m in matches:
            typer.echo(f"  {m}")
        raise typer.Exit(code=1)
    completed.remove(matches[0])
    save_completed(completed)
    typer.echo(f"✗ 취소: {matches[0]}")


# ─────────────────────────────────────────────────────────────
# 루프 (열기 → 테스트 → 완료 → 다음)
# ─────────────────────────────────────────────────────────────

def _ask(msg: str) -> str:
    try:
        return input(msg + " ").strip().lower()
    except (KeyboardInterrupt, EOFError):
        typer.echo()
        return "q"


def _test_path_for(target: Problem) -> Path:
    return TESTS_DIR / target.chapter / target.filename.replace(".scala", "_test.scala")


@app.command()
def loop(
    watch: Annotated[
        bool,
        typer.Option(
            "--watch", "-w",
            help="watch 모드. 기본은 1회 실행: 통과하면 자동 완료 + 다음.",
        ),
    ] = False,
) -> None:
    """미완료 문제 순회. 통과 시 자동 진행, 실패 시 Enter로 재실행."""
    chapter_filter = detect_chapter_from_cwd()
    last_opened: str | None = None

    while True:
        target = first_incomplete(chapter_filter)
        if target is None:
            scope = chapter_filter or "전체"
            typer.secho(f"\n🎉 {scope} 모두 완료!", fg=typer.colors.GREEN, bold=True)
            return

        if target.rel != last_opened:
            typer.secho(f"\n▶ {target.rel}", fg=typer.colors.CYAN, bold=True)
            subprocess.run(["code", "-r", str(target.path)], check=False)
            last_opened = target.rel

        test_file = _test_path_for(target)
        if not test_file.exists():
            typer.secho(
                f"  테스트 파일 없음: {test_file.relative_to(KO_DIR)}",
                fg=typer.colors.YELLOW,
            )
            ans = _ask("  [Enter=완료 처리 / s=건너뛰기 / q=종료]")
            if ans == "q":
                return
            if ans == "s":
                typer.echo("  건너뜁니다. 루프를 종료합니다.")
                return
            completed = load_completed()
            completed.add(target.rel)
            save_completed(completed)
            typer.secho(f"  ✓ 완료: {target.rel}", fg=typer.colors.GREEN)
            last_opened = None
            continue

        rc = _run_tests_rc([test_file], watch=watch)

        if watch:
            # watch는 Ctrl+C로만 끝나므로 통과/실패 구분이 의미 없다.
            ans = _ask("\n[Enter=완료+다음 / r=다시 / q=종료]")
            if ans == "q":
                return
            if ans == "r":
                continue
            # Enter 또는 기타: 완료 처리
            completed = load_completed()
            completed.add(target.rel)
            save_completed(completed)
            typer.secho(f"✓ 완료: {target.rel}", fg=typer.colors.GREEN, bold=True)
            last_opened = None
            continue

        if rc == 0:
            completed = load_completed()
            completed.add(target.rel)
            save_completed(completed)
            typer.secho(f"✓ 완료: {target.rel}", fg=typer.colors.GREEN, bold=True)
            last_opened = None
            continue

        ans = _ask("\n[Enter=재실행 / s=건너뛰기(미완료) / q=종료]")
        if ans == "q":
            return
        if ans == "s":
            typer.echo("건너뜁니다. 루프를 종료합니다.")
            return
        # Enter 또는 기타: 재실행


# ─────────────────────────────────────────────────────────────
# 채점 (scala-cli test)
# ─────────────────────────────────────────────────────────────

def _resolve_chapter(prefix: str) -> Path:
    matches = sorted(TESTS_DIR.glob(f"{prefix}_*"))
    if not matches:
        typer.secho(
            f"챕터 prefix '{prefix}' 에 해당하는 디렉토리가 {TESTS_DIR} 아래에 없습니다.",
            err=True,
            fg=typer.colors.RED,
        )
        raise typer.Exit(1)
    return matches[0]


def _find_tests(scope: Path, pattern: str) -> list[Path]:
    hits = sorted(scope.rglob(f"*{pattern}*_test.scala"))
    if not hits:
        typer.secho(
            f"'*{pattern}*_test.scala' 패턴에 매칭되는 파일이 {scope} 아래에 없습니다.",
            err=True,
            fg=typer.colors.RED,
        )
        raise typer.Exit(1)
    return hits


def _build_scala_cmd(targets: list[Path], watch: bool) -> list[str]:
    # 단일 테스트 파일을 input으로 주면 scala-cli가 같은 디렉토리의
    # project.scala / _helpers 성격의 파일을 자동 픽업하지 않으므로
    # 우리가 직접 포함시킨다.
    expanded: list[Path] = []
    seen: set[Path] = set()

    def add(p: Path) -> None:
        if p not in seen:
            expanded.append(p)
            seen.add(p)

    for t in targets:
        if t.is_file() and t.name.endswith("_test.scala"):
            proj = t.parent / "project.scala"
            if proj.exists():
                add(proj)
            for h in sorted(t.parent.glob("_*.scala")):
                add(h)
        add(t)
    cmd = ["scala-cli", "test"]
    if watch:
        cmd.append("--watch")
    cmd.extend(str(t) for t in expanded)
    return cmd


def _run_tests_rc(targets: list[Path], watch: bool = False) -> int:
    cmd = _build_scala_cmd(targets, watch)
    typer.secho("$ " + " ".join(cmd), fg=typer.colors.BRIGHT_BLACK)
    try:
        return subprocess.run(cmd).returncode
    except KeyboardInterrupt:
        return 130


def _run_tests(targets: list[Path], watch: bool = False) -> None:
    raise typer.Exit(_run_tests_rc(targets, watch))


def _list_tests(chapter: Optional[str]) -> None:
    scope = _resolve_chapter(chapter) if chapter else TESTS_DIR
    files = sorted(scope.rglob("*_test.scala"))
    if not files:
        typer.echo("(없음)")
        return
    for f in files:
        typer.echo(str(f.relative_to(KO_DIR)))


def _looks_like_chapter(token: str) -> bool:
    return bool(re.fullmatch(r"\d+", token))


@app.command("t")
def test_cmd(
    tokens: Annotated[
        Optional[list[str]],
        typer.Argument(
            help="[챕터 prefix] [이름]. 0~2개. 첫 토큰이 'ls' 면 목록 출력.",
            show_default=False,
        ),
    ] = None,
    watch: Annotated[
        bool,
        typer.Option(
            "--watch",
            "-w",
            help="파일 변경 시 자동으로 테스트를 다시 돌린다 (scala-cli --watch).",
        ),
    ] = False,
) -> None:
    """scala-cli로 테스트를 실행합니다."""
    tokens = tokens or []
    match tokens:
        case []:
            _run_tests([TESTS_DIR], watch=watch)
        case ["ls"]:
            _list_tests(None)
        case ["ls", ch]:
            _list_tests(ch)
        case [one] if _looks_like_chapter(one):
            _run_tests([_resolve_chapter(one)], watch=watch)
        case [one]:
            _run_tests(_find_tests(TESTS_DIR, one), watch=watch)
        case [ch, name]:
            _run_tests(_find_tests(_resolve_chapter(ch), name), watch=watch)
        case _:
            typer.secho(
                "인자는 최대 2개: [챕터] [이름]. 자세한 도움말은 --help.",
                err=True,
                fg=typer.colors.RED,
            )
            raise typer.Exit(64)


if __name__ == "__main__":
    app()
