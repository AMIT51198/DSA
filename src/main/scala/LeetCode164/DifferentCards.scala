package LeetCode164

import scala.collection.mutable

class DifferentCards {

  private case class Result(points: Int, left: Int)

  private def removeCards(seq: mutable.ArrayDeque[Int]): Result = {
    var ans = 0
    var left = 0
    while (seq.length > 1) {
      val first = seq.removeHead()
      val second = seq.removeHead()

      ans += first.min(second)
      seq.prepend((first - second).abs)
    }
    Result(ans, seq.headOption.getOrElse(0))
  }

  def score(cards: Array[String], x: Char): Int = {
    val filteredCards = cards.filter(card => card.contains(x) && card.length == 2)
    val groupedCardsWithFirstChar =
      filteredCards
        .filter(card => card(0) == x && card(1) != x)
        .groupBy(x => x)
        .map((a, b) => b.length)
        .toSeq

    val groupedCardsWithSecondChar =
      filteredCards
        .filter(card => card(1) == x && card(0) != x)
        .groupBy(x => x)
        .map((a, b) => b.length)
        .toSeq

    val allCardsWithSameChar = filteredCards.count(_ == s"$x$x")
    
    1
  }

}
