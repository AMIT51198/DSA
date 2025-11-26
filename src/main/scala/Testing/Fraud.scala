package Testing

import java.util.Scanner

object Fraud {
  def main(args: Array[String]): Unit = {
    val scanner = new Scanner(System.in)

    var n = scanner.nextInt()
    scanner.nextLine()

    val validCodes = (1 to n).map(_ => scanner.nextLine())

    n = scanner.nextInt()
    scanner.nextLine()

    val invalidCodes = (1 to n).map(_ => scanner.nextLine())

    n = scanner.nextInt()
    scanner.nextLine()

    val mccCodes = (1 to n).map(_ => {
      val str = scanner.nextLine()

      str.split(",")
    })

    n = scanner.nextInt()
    scanner.nextLine()

    val idMcc = (1 to n).map(_ => {
      val str = scanner.nextLine()

      str.split(",")
    })

    val threshold = scanner.nextInt()
    n = scanner.nextInt()
    scanner.nextLine()

    val charges = (1 to n).map(_ => {
      val str = scanner.nextLine()

      str.split(",")
    })


    /* Part 1 */

    val mp = charges.groupBy(_(2))
    val transactionsToConsider = mp.filter(_._2.length >= threshold)

    val finalTransactions = transactionsToConsider.filter(pair => {
      val mcc =
        idMcc
          .filter(x => x(0) == pair._1)
          .map(x => x(1))
          .head


      val thresholdPerCode =
        mccCodes
          .filter(x => x(0) == mcc)
          .map(_(1))
          .head
          .toFloat

      val fraudTransactions = pair._2.filter(transaction => invalidCodes.contains(transaction.last))

      val totalTransactions = pair._2.length.toFloat
      val invalidTransactions = fraudTransactions.length.toFloat
      (invalidTransactions / totalTransactions) >= thresholdPerCode

    })

    println(finalTransactions.keys.mkString(","))
  }
}
