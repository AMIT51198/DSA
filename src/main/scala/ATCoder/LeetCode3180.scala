package ATCoder

class LeetCode3180 {

  def maxTotalReward(arr: Array[Int]): Int = {
    val sortedArray = arr.sorted

    var dp = Array.fill(4000)(0)
    dp(0) = 1

    (1 to 4000).foreach(x => {
      arr.foreach(curr => {
        if (curr >  x / 2 && x >= curr) {
          dp(x) = dp(x).max(dp(x-curr))
        }
      })
    })

    dp.zipWithIndex.filter(x => x._1 == 1).map(_._2).max
  }

}
