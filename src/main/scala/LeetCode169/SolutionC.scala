package LeetCode169

object SolutionC {
  def longestSubarray(nums: Array[Int]): Int = {
    var prev = 1
    var ans = 1
    val incEnd = nums.indices.map(ind => {
      if (ind > 0 && nums(ind) >= nums(ind-1)) {
        prev += 1
        prev
      } else {
        prev = 1
        prev
      }
    })

    ans = incEnd.max
    prev = 1
    val incStart = nums.indices.reverse.map(ind => {
      if (ind < nums.length - 1 && nums(ind + 1) >= nums(ind)) {
        prev += 1
        prev
      } else {
        prev = 1
        prev
      }
    }).reverse

    val currMax =
      nums.indices.map(ind =>
        if (ind > 1 && nums(ind-2) <= nums(ind)) {
          incStart(ind) + incEnd(ind - 2) + 1
        } else if (ind > 0 && nums(ind-1) <= nums(ind)) {
          incStart(ind) + incEnd(ind - 1)
        } else {
          1
        }
      ).max

    currMax.max(ans)
  }
}
