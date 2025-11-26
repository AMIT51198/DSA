package Leetcode475

import scala.collection.mutable

object SolutionC {
  def maxPathScore(grid: Array[Array[Int]], k: Int): Int = {
    val arr = Array.ofDim[Int](grid.length, grid(0).length, k + 1)
    val m = grid.length
    val n = grid(0).length
    (0 to k).foreach(currK => {
      grid.indices.foreach(i => {
        grid(i).indices.foreach(j => {
          val currValue = grid(i)(j)
          val thirdDimension =
            if (currValue == 0) {
              currK
            } else {
              currK - 1
            }
          if (i == 0 && j == 0) {
            arr(i)(j)(currK) = grid(0)(0)
          } else {
            arr(i)(j)(currK) = -1
          }
          if (thirdDimension >= 0) {
            if (i > 0 && arr(i - 1)(j)(thirdDimension) != -1) {
              arr(i)(j)(currK) = arr(i)(j)(currK).max(grid(i)(j) + arr(i - 1)(j)(thirdDimension))
            }
            if (j > 0 && arr(i)(j - 1)(thirdDimension) != -1) {
              arr(i)(j)(currK) = arr(i)(j)(currK).max(grid(i)(j) + arr(i)(j - 1)(thirdDimension))
            }
          }
        })
      })
    })


    arr(m - 1)(n - 1)(k)
  }

}
