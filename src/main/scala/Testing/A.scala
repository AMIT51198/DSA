package Testing

import java.util.Scanner

object A {

  def main(args: Array[String]): Unit = {
      val scanner = new Scanner(System.in)
      var testCases = scanner.nextInt()
      while(testCases > 0) {
        val sz = scanner.nextInt()
        val str = scanner.next()
        var ans = calculateAns(str, sz, 'a')
        ans = ans.min(calculateAns(str, sz, 'b'))
        println(ans)
        testCases -= 1
      }
  }


  private def calculateAns(str: String, sz: Int, char: Char): Int = {
    val prefix = prefixArray(str, sz, char)
    val suffix = prefixArray(str.reverse, sz, char).reverse

    var ans = suffix(0)
    prefix.zipWithIndex.foreach{
      case (_, ind) =>
        if (ind < sz - 1) {
          ans = ans.min(prefix(ind) + suffix(ind + 1))
        } else {
          ans = ans.min(prefix(ind))
        }
    }
    ans
  }

  private def prefixArray(str: String, sz: Int, ch: Char): Array[Int] = {
    val prefix = Array.fill[Int](sz)(0)
    var curr = 0
    str.zipWithIndex.foreach {
      case (char, ind) =>
        if (char == ch) {
          prefix(ind) = curr
          curr += 1
        } else {
          prefix(ind) = curr
          if (ind > 0)
            prefix(ind) += prefix(ind - 1)
        }
    }

    prefix
  }

}
