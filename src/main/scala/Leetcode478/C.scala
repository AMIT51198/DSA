package Leetcode478

import scala.collection.mutable

class C {
  def minMirrorPairDistance(nums: Array[Int]): Int = {
    val reversedNums = nums.reverse
    val map = mutable.Map[Long, Int]()
    var ans = nums.length + 1
    
    reversedNums.indices.foreach(ind => {
      val reversedNum = nums(ind).toString.reverse.toLong
      if (map.contains(reversedNum)) {
        ans = ans.min(ind - map(reversedNum))
      }
      map(nums(ind)) = ind
    })
  }
}
