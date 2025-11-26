package Leetcode475.SolutionBTest

import org.scalatest.funsuite.AnyFunSuite
import ATCoder.LeetCode3180
import Caches.LRUCache
import Graph.RottenOranges
import Leetcode168.{A, B, C}
import Leetcode475.SolutionC
import Leetcode475.SolutionB

class SolutionB extends AnyFunSuite {

  test("should check the basic test") {
    val array = Array(1, 1, 1, 1, 2, 2)
    val ans = SolutionB.minimumDistance(array)

    assertResult(4)(ans)
  }

  test("testing solution C of leetcode 475") {
    val arr = Array(Array(0, 1), Array(2, 2))
    val k = 2

    val ans = SolutionC.maxPathScore(arr, k)

    assertResult(4)(ans)
  }

  test("LRU Cache testing") {
    val instance = LRUCache(capacity = 2)

    instance.put(1, 1)
    instance.put(2, 2)
    println(instance.get(1))
    instance.put(3, 3)

    println(instance.get(2))
    instance.put(4, 4)

    println(instance.get(1))
    println(instance.get(3))
    println(instance.get(4))

    /*
    [[2],[1,1],[2,2],[1],[3,3],[2],[4,4],[1],[3],[4]]
     */
  }

  test("max Total Reward") {
    val leetcode3180 = new LeetCode3180()

    val arr = Array(1,6,4,3,2)

    assertResult(11)(leetcode3180.maxTotalReward(arr))
  }

  test("Leetcode 168") {
    val leetcode168 = new A()

    val smallest = leetcode168.lexSmallest("zxy")
    assertResult("xzy")(smallest)

    val B = new B()
    val s = B.maxSumOfSquares(2, 9)
    assertResult("90")(s)

    val c = new C()
    val ans = c.minOperations(Array(2, 8), Array(1, 7, 3))
    assertResult(4)(ans)
  }

  test("temp") {
    val x = ('9' + 0).toChar
    assertResult("9")(x.toString)
  }

  test("Rotten Oranges 1") {
    val grid = Array(Array(2,1,1),Array(1,1,0),Array(0,1,1))
    val oranges = new RottenOranges

    assertResult(oranges.orangesRotting(grid))(4)
  }

  test("Rotten Oranges 2") {
    val grid = Array(Array(2, 1, 1), Array(0,1,1), Array(1,0,1))
    val oranges = new RottenOranges

    assertResult(oranges.orangesRotting(grid))(-1)
  }

}
