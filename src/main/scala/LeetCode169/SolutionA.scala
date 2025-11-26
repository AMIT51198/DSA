package LeetCode169

object SolutionA {
  def minMoves(nums: Array[Int]): Int = {
    val maximumNum = nums.max
    nums.map(x => (maximumNum - x)).sum
  }
}
