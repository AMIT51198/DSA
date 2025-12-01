package LeetCode164

class LeastFrequent {
  object Solution {
    
    implicit val ordering: Ordering[(Char, Int)] =  Ordering {
      (a, b) => 
        if (a._2 < b._2) {
          -1
        } else if (a._2 == b._2) {
          if (a._1 < b._1)
            -1
          else 
            1
        } else {
          1
        }
    }

    def getLeastFrequentDigit(n: Int): Int = {
      val strRepresentation = n.toString
      val mp = strRepresentation.groupBy(x => x)
      val mapWithLength = mp.map((a, b) => (a, b.length)).toArray.min
      mapWithLength._1.toString.toInt
    }
  }
}
