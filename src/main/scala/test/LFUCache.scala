package test

import scala.collection.mutable

class LFUCache(capacity: Int) {

  case class Node(
                   key: Int,
                   var value: Int,
                   var freq: Int = 1,
                   var prev: Option[Node] = None,
                   var next: Option[Node] = None
                 )

  class DLinkedList {
    private val head = Node(-1, -1)
    private val tail = Node(-1, -1)

    head.next = Some(tail)
    tail.prev = Some(head)

    var size = 0

    def addNode(node: Node): Unit = {
      val first = head.next.get

      node.prev = Some(head)
      node.next = Some(first)

      head.next = Some(node)
      first.prev = Some(node)

      size += 1
    }

    def removeNode(node: Node): Unit = {
      val p = node.prev.get
      val n = node.next.get

      p.next = Some(n)
      n.prev = Some(p)

      size -= 1
    }

    def removeLast(): Node = {
      val last = tail.prev.get
      removeNode(last)
      last
    }

    def isEmpty: Boolean = size == 0
  }

  private val cache = mutable.Map.empty[Int, Node]
  private val freqMap = mutable.Map.empty[Int, DLinkedList]
  private var minFreq = 0
  private var currSize = 0

  def get(key: Int): Int = {
    cache.get(key) match {
      case None => -1
      case Some(node) =>
        updateFreq(node)
        node.value
    }
  }

  def put(key: Int, value: Int): Unit = {
    if (capacity == 0) return

    cache.get(key) match {
      case Some(node) =>
        node.value = value
        updateFreq(node)

      case None =>
        if (currSize >= capacity) {
          val list = freqMap(minFreq)
          val removed = list.removeLast()
          cache -= removed.key
          currSize -= 1
        }

        val newNode = Node(key, value)
        val list = freqMap.getOrElseUpdate(1, new DLinkedList())
        list.addNode(newNode)

        cache(key) = newNode
        minFreq = 1
        currSize += 1
    }
  }

  private def updateFreq(node: Node): Unit = {
    val oldFreq = node.freq
    val oldList = freqMap(oldFreq)

    oldList.removeNode(node)

    if (oldFreq == minFreq && oldList.isEmpty) {
      minFreq += 1
    }

    node.freq += 1
    val newList = freqMap.getOrElseUpdate(node.freq, new DLinkedList())
    newList.addNode(node)
  }
}


/**
 * Your LFUCache object will be instantiated and called as such:
 * val obj = new LFUCache(capacity)
 * val param_1 = obj.get(key)
 * obj.put(key,value)
 */
