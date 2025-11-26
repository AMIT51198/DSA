package Testing

import java.util.Scanner

import scala.collection.mutable

object B {
  def main(args: Array[String]): Unit = {
    val scanner = new Scanner(System.in)
    var testCases = scanner.nextInt()
    while(testCases > 0) {
      val sz = scanner.nextInt()
      val str = scanner.next()

      val countA = str.foldLeft(0)((curr, char) => {
        if (char == 'a')
          curr + 1
        else curr
      })

      val countB = str.foldLeft(0)((curr, char) => {
        if (char == 'b')
          curr + 1
        else
          curr
      })

      val finalStr =
        if (countA > countB)
          str
        else
          str.map(x => {
            if (x == 'a')
              'b'
            else
              'a'
          })

      val totalDiff = (countA - countB).abs
      if (totalDiff == 0)
        println(0)
      else {
        val map = mutable.Map[Int, Int]()
        map += ( -1 -> 0)
        val ans = finalStr.zipWithIndex.foldLeft((-1, 0))((curr, char) => {
          val currentCount =
            if(char._1 == 'a')
              curr._2 + 1
            else
              curr._2 - 1

          val ans =
            if (map.contains(currentCount - totalDiff)) {
              if (curr._1 == -1)
                char._2 - map(currentCount - totalDiff) + 1
              else
                curr._1.min(char._2 - map(currentCount - totalDiff) + 1)
            } else {
              curr._1  // provide a default value for when condition is false
            }

          map += (currentCount -> char._2)
          (currentCount, ans)
        })

        println(ans)
      }
      testCases -= 1
    }
  }
}
