package CF1061

import java.util.Scanner

import scala.collection.mutable.ArrayBuffer

object B {
  def main(args: Array[String]): Unit = {
    val scanner = new Scanner(System.in)
    var testCases = scanner.nextInt()
    while(testCases > 0) {
      val n = scanner.nextInt()
      var q = scanner.nextInt()
      val str = scanner.next()
      val arr = ArrayBuffer[Int]()
      var curr = 0
      str.zipWithIndex.foreach(char => {
        if (char._1 == 'A') {
          curr += 1
        } else {
          if (char._2 > 0 && str(char._2 - 1) != 'B') {
            arr += curr
          }
          arr += 0
          curr = 0
        }
      })
      if ( curr > 0 )
        arr += curr

      while(q > 0) {
        println(getAns(arr.toArray, scanner.nextLong()))
        q -= 1
      }

      testCases = testCases -1
    }
  }

  private def getAns(arr: Array[Int], num: Long): Long = {
    var ans = 0L
    var curr = num
    if (arr.length == 1 && arr(0) > 0) {
      curr
    } else {
      while(curr > 0) {
        arr.foreach(op => {
          if (op == 0 && curr > 0) {
            ans += 1
            curr /= 2
          } else if (curr > 0) {
            if (curr < op) {
              ans += curr
              curr = 0
            } else {
              curr -= op
              ans += op
            }
          }
        })
      }
      ans
    }
  }
}
