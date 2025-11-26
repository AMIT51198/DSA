package CF2167

import java.util.Scanner

object B {
  private val scanner = new Scanner(System.in)
  private val testCases = scanner.nextInt()

  def main(args: Array[String]): Unit = {
    (1 to testCases).foreach(index => {
      val sz = scanner.nextInt()
      val name1 = scanner.next()
      val name2 = scanner.next()

      val name1Sorted = name1.sorted
      val name2Sorted = name2.sorted

      if (name1Sorted == name2Sorted)
        println("YES")
      else
        println("NO")
    })
  }
}
