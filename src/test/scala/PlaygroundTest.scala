import org.scalatest.funsuite.AnyFunSuite

class PlaygroundTest extends AnyFunSuite {

  test("sorting array test") {
    val playGround = new PlayGround
    val seq = Seq((1, 2), (3, 4), (6, 5))
    val expectedSeq = Seq((1,2),(3,4),(5,6))

    assertResult(expectedSeq)(playGround.sortSeq(seq))
  }

}
