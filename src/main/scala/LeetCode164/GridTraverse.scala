package LeetCode164

class GridTraverse {

  private case class Movements(left: BigInt = 0, up: BigInt = 0, total: BigInt = 0)

  private def isValid(x: Int, y: Int, m: Int, n: Int): Boolean = {
    if (x >= 0 && y >= 0 && x < m && y < n)
      true
    else
      false
  }

  def uniquePaths(grid: Array[Array[Int]]): Int = {
    val m = grid.length
    val n = grid(0).length
    val mod = 1_000_000_007

    val dp = Array.fill[Movements](m, n)(Movements())
    dp(0)(0) = dp(0)(0).copy(total = 1)

    (0 until m).foreach(i => {
      (0 until n).foreach(j => {

        if (i - 1 >= 0) {
          val prevX = i - 1
          if (grid(i)(j) == 1) {
            dp(i)(j) = dp(i)(j).copy(up = dp(prevX)(j).left.max(dp(prevX)(j).total))
          } else {
            dp(i)(j) = dp(i)(j).copy(total = dp(prevX)(j).left.max(dp(prevX)(j).total))
          }
        }

        if (j - 1 >= 0) {
          val prevY = j - 1
          if (grid(i)(j) == 1) {
            dp(i)(j) = dp(i)(j).copy(left = dp(i)(prevY).up.max(dp(i)(prevY).total))
          } else {
            val currTotal = dp(i)(j).total
            dp(i)(j) = dp(i)(j).copy(total = (currTotal + dp(i)(prevY).up.max(dp(i)(prevY).total)).%(mod))
          }
        }
      })
    })

    dp(m - 1)(n - 1).total.toInt
  }

}
