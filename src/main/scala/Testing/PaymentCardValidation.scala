package Testing

import java.util.Scanner

object PaymentCardValidation {
  def main(args: Array[String]): Unit = {
    val scanner = new Scanner(System.in)

    val testCases = scanner.nextInt()
    var ind = 0
    while (ind < testCases) {
      val card = scanner.next()

      val network = if (card(0) == '4') {
        if (Seq(13, 16, 19).contains(card.length))
          "VISA"
        else
          "UNKNOWN"
      } else if (card.take(2) == "37" || card.take(2) == "34") {
        if (card.length == 15)
          "AMEX"
        else
          "UNKNOWN"
      } else {
        val num2 = card.take(2).toInt
        val num4 = card.take(4).toInt
        if (card.length == 16 && ((num2 >= 51 && num2 <= 55) || (num4 >= 2221 && num4 <= 2720)))
          "MASTERCARD"
        else
          "UNKNOWN"
      }

      val validity = if (network != "UNKNOWN") {
        lunAlgo(card)
      } else {
        "INVALID"
      }

      println(s"$ind $network $validity")

      ind += 1
    }

  }

  private def lunAlgo(card: String): String = {
    val reveredCard = card.reverse
    val finalNUm = reveredCard.indices.foldLeft(0)((curr, ind) => {
      val currNum = if ((ind % 2) == 1) {
        val num = 2 * reveredCard(ind).asDigit
        if (num > 9)
          curr + num - 9
        else
          curr + num
      } else {
        curr + reveredCard(ind).asDigit
      }

      currNum
    })

    if ((finalNUm % 10) == 0)
      "VALID"
    else
      "INVALID"
  }
}
