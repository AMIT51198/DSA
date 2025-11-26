package Leetcode475

object SolutionA {
  def minimumDistance(nums: Array[Int]): Int = {

    def calculateDiffScore(i: Int, j: Int, k: Int): Int =
      (i - j).abs + (j - k).abs + (k - i).abs

    val ans = (1 to 100).flatMap { num =>

      val indices = nums.indices.filter(ind => nums(ind) == num)

      indices.map { ind =>
        if (indices.length > 2) {
          val i = indices.last
          val j = indices(indices.length - 2)
          val k = indices(indices.length - 3)
          calculateDiffScore(i, j, k)
        } else {
          10000
        }
      }
    }.min

    if (ans == 10000)
      -1
    else
      ans
  }
}
