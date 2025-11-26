package Graph

import scala.collection.mutable

class RottenOranges {

  private def isStepAlright(x: Int, y: Int, m: Int, n: Int): Boolean = {
    if (x >= 0 && x < m && y >= 0 && y < n) {
      true
    } else {
      false
    }
  }

  def orangesRotting(grid: Array[Array[Int]]): Int = {
    val visit = Array.fill[Int](grid.length, grid(0).length)(0)
    val queue = mutable.Queue[(Int, Int)]()
    var count = 0
    grid.indices.foreach(x => {
      grid(x).indices.foreach(y => {
        if (grid(x)(y) == 2) {
          queue.append((x, y))
        } else if (grid(x)(y) == 1) {
          count = count + 1
        }
      })
    })

    queue.append((-1, -1))

    val stepArray = Array((0, 1), (1, 0), (0, -1), (-1, 0))
    val m = grid.length
    val n = grid(0).length
    var ans = 0
    var totalOranges = 0

    while(queue.length > 1) {
      var curr = queue.removeHead()
      if (curr._1 == -1) {
        ans += 1
        curr = queue.removeHead()
        queue.append((-1, -1))
      }

      if (curr._1 == -1) {
        queue.removeHead()
      } else {
        val x = curr._1
        val y = curr._2
        visit(x)(y) = 1

        stepArray.foreach {
          (a, b) =>
            val newX = x + a
            val newY = y + b

            if (isStepAlright(newX, newY, m, n) && visit(newX)(newY) == 0 && grid(newX)(newY) == 1) {
              visit(newX)(newY) = 1
              queue.append((newX, newY))
              totalOranges += 1
            }
        }
      }
    }

    if (totalOranges != count) {
      -1
    } else {
      ans
    }
  }

}
