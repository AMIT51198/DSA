package CF1061

import java.util.Scanner

object A {
  def main(args: Array[String]): Unit = {
    val scanner = new Scanner(System.in)
    var testCases = scanner.nextInt()
    while(testCases > 0) {
      var num = scanner.nextLong()
      var ans = 0L
      while((num / 3 ) > 0) {
        ans += (num / 3)
        num = (num / 3) + (num % 3)
      }

      println(ans)
      testCases -= 1
    }
  }
}
