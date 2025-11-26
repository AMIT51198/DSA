package CF2167

import scala.io.StdIn

object C {
  def main(args: Array[String]): Unit = {

    val testCases = StdIn.readInt()

    (1 to testCases).foreach(_ => {
      val sz = StdIn.readInt()

      val seq = StdIn.readLine().split(" ").map(_.toInt)
      var cnt = 0

      val zero = seq.map(x => (x % 2)).contains(0)
      val one = seq.map(x => (x % 2)).contains(1)

      val sol =
        if (zero && one)
          seq.sorted
        else
          seq
      sol.foreach(x => print(s"${x} "))
      println
    })
  }
}
