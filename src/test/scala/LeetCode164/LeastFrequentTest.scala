package LeetCode164

import org.scalatest.funsuite.AnyFunSuite

class LeastFrequentTest extends AnyFunSuite {

  test("test least frequent test") {
      val leastFrequent = new LeastFrequent()
      val ans = leastFrequent.Solution.getLeastFrequentDigit(723344511)
      assertResult(2)(ans)
  }

}
