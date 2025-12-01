package LeetCode164

import org.scalatest.funsuite.AnyFunSuite

class DifferentCardsTest extends AnyFunSuite {

  test ("testing deck of cards") {
    val differentCards = new DifferentCards()
    val cards = Array("ba","bc","bc","bb","bb","bb")

    assertResult(3)(differentCards.score(cards, 'b'))
  }

}
