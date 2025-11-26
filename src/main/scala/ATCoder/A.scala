package ATCoder

import scala.collection.mutable

object A {
  def minWindow(s: String, t: String): String = {
    val targetMap = mutable.Map[Char, Int]()
    t.foreach(x => {
      targetMap.getOrElseUpdate(x, 0)
      targetMap(x) += 1
    })
    val targetKeys = targetMap.keys

    var l = 0
    var r = 0

    val sz = s.length()
    val mp = mutable.Map[Char, Int]()
    var ans = -1
    var indices = (0, 0)
    s.indices.foreach(ind => {
      mp.getOrElseUpdate(s(ind), 0)
      mp(s(ind)) += 1

      while (check(mp, targetMap)) {
        if (ans == -1) {
          ans = ind - l + 1
          indices = (l, ind)
        } else if (ans > ind - l + 1) {
          ans = ind - l + 1
          indices = (l, ind)
        }

        targetMap(s(l)) -= 1
        l += 1
      }
    })

    if (ans == -1) {
      ""
    } else {
      s.slice(indices._1, indices._2)
    }
  }

  private def check(srcMap: mutable.Map[Char, Int], destMap: mutable.Map[Char, Int]): Boolean = {
    val keys = destMap.keys

    keys
      .map(key => {
        if (srcMap.contains(key) && srcMap(key) >= destMap(key)) {
          true
        } else {
          false
        }
      })
      .reduce(_ && _)
  }
}
