package CF2167

import scala.io.StdIn

object D {
  def main(args: Array[String]): Unit = {
    val testCases = StdIn.readLine().toInt

    val prime = getPrimes
    (1 to testCases).foreach(testCase => {
      val sz = StdIn.readLine().toInt
      val seq = StdIn.readLine().split(" ").map(_.toLong)

      val result =
        prime.find(num => {
          val isAns = seq.find(x => x%num != 0)
          isAns match {
            case Some(value) => true
            case None => false
          }
        })

      result match {
        case Some(value) => print(s"$value \n")
        case None => print("-1 \n")
      }
    })
  }

  private def getPrimes: Seq[Int] = {
    val limit = 2*100000
    val isPrime = Array.fill(limit + 1)(true)
    val primes = scala.collection.mutable.ArrayBuffer[Int]()

    isPrime(0) = false
    isPrime(1) = false

    (2 to limit).foreach(x => {
      if (isPrime(x)) {
        primes += x

        var multiple = x * 2L
        while (multiple <= limit) {
          isPrime(multiple.toInt) = false
          multiple += x
        }
      }
    })

    primes.toSeq
  }

}
