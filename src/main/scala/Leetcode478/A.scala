package Leetcode478

class A {
  def countElements(nums: Array[Int], k: Int): Int = {
    if (k == 0) {
      nums.length
    } else {
      val sortedArray = nums.sorted.reverse
      var cnt = 0
      var prev = 0
      var ans = 0
      sortedArray.indices.foreach(ind => {
        if (ind > 0 && sortedArray(ind) > sortedArray(ind - 1)) 
          prev = cnt

        print(prev)
        print(s" ${cnt}\n")
        if (prev >= k)
          ans += 1
        cnt += 1
      })
      ans
    }
  }
}
