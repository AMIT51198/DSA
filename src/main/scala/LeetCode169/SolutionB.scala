package LeetCode169

object SolutionB {
  def countMajoritySubarrays(nums: Array[Int], target: Int): Int = {
    var ans = 0
    nums.indices.foreach(ind => {
      var curr = 0
      var sz = 0
      for(j <- ind to 0 by - 1) {
        if (nums(j) == target) {
          curr += 1
        }
        sz += 1
        if (curr > sz / 2)
          ans += 1
      }
    })
    ans
  }
}
