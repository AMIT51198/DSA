package Leetcode168

class B {
  def maxSumOfSquares(num: Int, sum: Int): String = {
    val ans = Array.fill[Char](num)('0')
    val finalSum = (1 to num).foldLeft(sum)((currSum, currNum) => {
      val leftIndices = num - currNum + 1
      if (currSum <= 9 * leftIndices && currSum >= 0) {
        if (currSum <= 9) {
          ans(currNum - 1) = ('0' + currSum).toChar
          0
        } else {
          ans(currNum - 1) = '9'
          currSum - 9
        }
      } else {
        currSum
      }
    })

    if (finalSum == 0) {
      ans.mkString("")
    } else {
      ""
    }
  }
}
