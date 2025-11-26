package StripeInterview

import java.util.Scanner

object Solution {
  def main(args: Array[String]): Unit = {
    val payment = "paymentX,700,Bank transfer"
    val invoices = Array("invoiceA,2024-01-01,1000", "invoiceB,2025-02-01,700", "invoiceB,2024-02-01,1000", "invoiceZ,2023-02-01,1000")
    val forgiveNess = 300

    val paymentId = payment.split(",")(0)
    val amount = payment.split(",")(1).toInt
    val paymentMode = payment.split(",").last

    val payments = invoices.filter(x => x.split(",")(2).toInt == amount).map(x => x.split(","))

    if (payments.nonEmpty) {
        val foundPayment = payments.minBy(x => x(1))
        println(s"$paymentId pays off ${foundPayment(2)} for ${paymentMode} due on ${foundPayment(1)}")
    } else {
      val paymentWithForgiveness =
        invoices
          .filter(x => (x.split(",")(2).toInt) >= amount - forgiveNess && (x.split(",")(2).toInt) <= amount + forgiveNess)
          .map(x => x.split(","))

      if (paymentWithForgiveness.nonEmpty) {
        val paymentUpdated = paymentWithForgiveness.minBy(x => x(1))
        val diffInAmount = (paymentUpdated(2).toInt - amount).abs
        println(s"$paymentId pays off ${paymentUpdated(2)} for ${paymentUpdated(0)} due on ${paymentUpdated(1)} ($diffInAmount) forgiven")
      }
    }
  }
}
