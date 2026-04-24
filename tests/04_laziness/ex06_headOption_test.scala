package ko.ch04

import ko.common.*
import TestHelpers.*

class Ex06Test extends PropSuite:
  test("Ex06.headOption — Empty 는 None, Cons 는 head 로 Some")(genIntLazyList):
    case LazyList.Empty      => assert(LazyList.Empty.headOption.isEmpty)
    case LazyList.Cons(h, t) => assert(LazyList.Cons(h, t).headOption.contains(h()))
