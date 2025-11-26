package Caches

import org.scalatest.funsuite.AnyFunSuite

class LRUCacheTest extends AnyFunSuite {
  test("sequence: LRUCache operations") {
    val cache = new LRUCache(2)

    cache.put(1, 1)
    cache.put(2, 2)
    assertResult(1)(cache.get(1))

    cache.put(3, 3)
    assertResult(-1)(cache.get(2))

    cache.put(4, 4)
    assertResult(-1)(cache.get(1))
    assertResult(3)(cache.get(3))
    assertResult(4)(cache.get(4))
  }
}

