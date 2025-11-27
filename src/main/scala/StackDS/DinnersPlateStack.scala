package StackDS

import scala.collection.mutable

class DinnersPlateStack(capacity: Int) {

  private val map = mutable.Map[Int, Array[Int]]()

  def push(value: Int): Unit = {
    val keys = map.keys

    var cntInd = 0
    var isFound = 0
    keys.toArray.sorted.foreach(x => {
      if (map(x).length < capacity && isFound == 0) {
        isFound = 1
        cntInd = x
      }
    })


    if (isFound == 0) {
      cntInd = keys.size
    }

    if (map.contains(cntInd)) {
      map(cntInd) :+ value
    } else {
      map(cntInd) = Array(value)
    }
  }

  def pop(): Int = {
    val keys = map.keys
    val nonEmptyReverseSorted = keys.toArray.sorted.reverse

    if (nonEmptyReverseSorted.isEmpty) {
      -1
    } else {
      val ind = nonEmptyReverseSorted.head
      val arr = map(ind)
      val elem = map(ind).last
      if (arr.length != 1) {
        map(ind) = arr.slice(0, arr.length - 1)
      } else {
        map.remove(ind)
      }
      elem
    }
  }

  def popAtIndex(ind: Int): Int = {
    val keys = map.keys
    if (!keys.toArray.contains(ind)) {
      -1
    } else {
      val arr = map(ind)
      val elem = map(ind).last
      if (arr.length != 1) {
        map(ind) = arr.slice(0, arr.length - 1)
      } else {
        map.remove(ind)
      }
      elem
    }
  }


  def printMap(): Unit = {
    map.foreach((key, value) => {
      println(s"$key: ${map(key).mkString(" ")}")
    })
  }
}
