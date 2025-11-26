package Testing

import java.util.Scanner

object card {
  def main(args: Array[String]): Unit = {
    val scanner = new Scanner(System.in)
    val bin = scanner.nextLong()

    val n = scanner.nextInt()
    scanner.nextLine()

    val cards = (1 to n).map(_ => scanner.nextLine().split(",")).sortBy(x => x(0)).toArray

    val sz = cards.length - 1

    (0 to sz).foreach(index => {
      val details = cards(index)

      val elem = if (index == 0) {
        Array("0000000000", details(1), details(2))
      } else {
        val start = cards(index - 1)(1).toLong + 1
        val end = start.max(details(1).toLong)
        Array(start.toString, end.toString, details(2))
      }

      cards(index) =
        if (index == sz) {
          Array(elem(0), "9999999999", elem(2))
        } else {
          elem
        }
    })

    cards.foreach(ans => {
      println(s"$bin${ans(0)},$bin${ans(1)},${ans(2)}")
    })
  }
}
