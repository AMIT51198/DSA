package Leetcode475

import scala.collection.mutable

object SolutionB {
  def minimumDistance(nums: Array[Int]): Int = {

    def absDiff(i: Int, j: Int, k: Int): Int = {
      (i - j).abs + (j -k).abs + (k - i).abs
    }

    val map = mutable.Map[Int, mutable.ArrayDeque[Int]]()

    val ans  =
      nums.indices.map(ind => {
        if (map.contains(nums(ind))) {
          map(nums(ind)).append(ind)
          if (map(nums(ind)).length > 3) {
            map(nums(ind)).removeHead()
          }

          if (map(nums(ind)).length == 3) {
            absDiff(map(nums(ind))(0), map(nums(ind))(1), map(nums(ind))(2))
          } else {
            3 * 100000
          }
        } else {
          map += (nums(ind) -> mutable.ArrayDeque[Int](ind))
          3 * 100000
        }
      }).min

    if (ans == 3 * 100000) {
      -1
    } else {
      ans
    }

  }
}
