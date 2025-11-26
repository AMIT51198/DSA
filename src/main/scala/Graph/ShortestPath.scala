package Graph

import scala.collection.mutable

class ShortestPath {
  def findCheapestPrice(n: Int, flights: Array[Array[Int]], src: Int, dst: Int, k: Int): Int = {
    val adj: mutable.Map[Int, Array[(Int, Int)]] = mutable.Map.empty
    for(Array(a, b, c) <- flights) {
      adj(a) -> adj.getOrElse(a, Array.empty[(Int, Int)]).appended((b, c))
    }


    10
  }

}
