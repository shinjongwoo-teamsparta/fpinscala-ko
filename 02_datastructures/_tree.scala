package ko.ch02

// ══════════════════════════════════════════════════════════════════
// 02장 공용 ADT: 이진 트리
//
// Tree 는 Leaf 와 Branch 두 생성자를 갖는 이진 트리. 각 exercise 파일은
// 이 enum 위에 extension method를 추가하거나 (t.depth, t.map(f) 등),
// 정적 함수를 추가하여(Tree[Int] 전용 t.firstPositive 등) 확장한다.
//
// 아래 object Tree.size 는 책이 예제로 제공한 재귀 정의. 학습자가 같은
// 스타일을 참고할 수 있게 남겨 둔다.
// ══════════════════════════════════════════════════════════════════

enum Tree[+A]:
  case Leaf(value: A)
  case Branch(left: Tree[A], right: Tree[A])

  /** 노드 수. 책 예제 — Branch는 자신 + 좌우 재귀 합. */
  def size: Int = this match
    case Tree.Leaf(_)      => 1
    case Tree.Branch(l, r) => 1 + l.size + r.size

object Tree:
  /** enum 내부 size 와 동일한 기능을 companion 함수 형태로도 보여 주는 예제. */
  def size[A](t: Tree[A]): Int = t match
    case Leaf(_)      => 1
    case Branch(l, r) => 1 + size(l) + size(r)
