package Leetcode168

class C {
  def minOperations(nums1: Array[Int], nums2: Array[Int]): Int = {
    val lastElement = nums2.last
    var isLastElementSecured = false

    val ops: Long = nums1.indices.foldLeft(0L)((curr, ind) => {
      val left = nums1(ind).min(nums2(ind))
      val right = nums1(ind).max(nums2(ind))
      if (lastElement >= left && lastElement <= right && !isLastElementSecured) {
        isLastElementSecured = true
        curr + (right - left).toLong + 1L
      } else {
        curr + (right - left).toLong
      }
    })

    isLastElementSecured match
      case false =>
        val mini = ((nums1 ++ nums2.take(nums1.length)).map(x => (x-lastElement).abs)).min
        (ops + mini + 1).toInt
      case true =>
        ops.toInt
  }

}
