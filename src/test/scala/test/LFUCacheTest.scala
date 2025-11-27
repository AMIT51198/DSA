package test

import org.scalatest.funsuite.AnyFunSuite

class LFUCacheTest extends AnyFunSuite {

  test("testing the testing class") {
    val testingClass = new LFUCache(10)
    assertResult(4)(testingClass.get(10))
  }

}
