package ko.ch11

// ══════════════════════════════════════════════════════════════════
// Exercise 12.13c — Traverse[Tree]
//
// Tree 는 rose tree(가변 분기).
//
//   case class Tree[+A](head: A, tail: List[Tree[A]])
//
//   def treeTraverse: Traverse[Tree]
//     .traverse[G: Applicative, A, B](ta: Tree[A])(f: A => G[B]): G[Tree[B]]
//
// 힌트 — head 와 tail 을 각각 traverse 한 뒤 map2 로 Tree 재조립:
//   · f(ta.head)                        : G[B]
//   · ta.tail.traverse(t => t.traverse(f)) : G[List[Tree[B]]]
//   · 두 결과를 map2(Tree(_, _))
//
// 내부 재귀 호출에서 `listTraverse` 에 대한 extension `traverse` 가
// 필요하다 — import Traverse.listTraverse (학습자가 Ex09 를 이미 풀었다고
// 가정해도 되고, listTraverse given 이 주어져 있다면 그것을 쓰면 된다).
// ══════════════════════════════════════════════════════════════════

object Ex11:

  def treeTraverse: Traverse[Tree] = ???
