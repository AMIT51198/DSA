package LeetCode164

import org.scalatest.funsuite.AnyFunSuite

class GridTraverseTest extends AnyFunSuite {

  test("Find unique paths") {
    val gridTraverse = new GridTraverse
    val test = Array(Array(0, 1, 1), Array(1, 1, 0))

    assertResult(1)(gridTraverse.uniquePaths(test))
  }

}


