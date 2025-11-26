package Leetcode168

class A {
  private def compareString(s1: String, s2: String): String = {
      if (s1 < s2) {
        s1
      } else {
        s2
      }
  }
  
  def lexSmallest(s: String): String = {
    val str = s
    s.indices.foldLeft(str)((curr, ind) => {
      val inversedS = s.take(ind + 1).reverse + s.substring(ind + 1)
      val inversedSFromEnd = s.take(ind + 1) + s.substring(ind + 1).reverse

      val currSmallest = compareString(inversedS, inversedSFromEnd)
      compareString(currSmallest, curr)
    })
  }
}