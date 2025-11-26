package Testing

import scala.annotation.tailrec

object Solution {
  @tailrec
  private def gcd(a: Long, b: Long): Long = {
    if (b == 0) a else gcd(b, a % b)
  }
  
  private def lcm(a: Long, b: Long): Long = {
    (a * b) / gcd (a, b)
  }

  def minimumTime(d: Array[Int], r: Array[Int]): Long = {
    val notAvailable = (d(0).toFloat / r(0).toFloat).ceil.toLong
    val first = d(0).toLong  + notAvailable

    val alreadyUsed = notAvailable - (d(0).toFloat / lcm(r(0), r(1)).toFloat).ceil.toLong
    val d2 = d(1) - alreadyUsed - ((first + 1) % r(1))
    
    val secondNotAvailable = (d2 + (d2.toFloat / r(1).toFloat).ceil).toLong
    
    first + secondNotAvailable
  }
}