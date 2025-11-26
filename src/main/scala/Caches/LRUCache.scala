package Caches

import scala.collection.mutable

class LRUCache(_capacity: Int) {

  case class Node(var key: Int, var value: Int, var prev: Node = null, var next: Node = null)

  private val hashMap = mutable.Map[Int, Node]()
  private var head: Node = null
  private var tail: Node = null

  private def addToHead(node: Node): Unit = {
    node.next = head
    node.prev = null
    if (head != null) head.prev = node
    head = node
    if (tail == null) tail = head
  }

  private def removeNode(node: Node): Unit = {
    if (node.prev != null) node.prev.next = node.next else head = node.next
    if (node.next != null) node.next.prev = node.prev else tail = node.prev
  }

  private def moveToHead(node: Node): Unit = {
    removeNode(node)
    addToHead(node)
  }

  private def removeTail(): Unit = {
    hashMap.remove(tail.key)
    removeNode(tail)
  }

  def get(key: Int): Int = {
    hashMap.get(key) match {
      case Some(node) =>
        moveToHead(node)
        node.value
      case None => -1
    }
  }

  def put(key: Int, value: Int): Unit = {
    hashMap.get(key) match {
      case Some(node) =>
        node.value = value
        moveToHead(node)
      case None =>
        val newNode = Node(key, value)
        hashMap(key) = newNode
        addToHead(newNode)

        if (hashMap.size > _capacity)
          removeTail()
    }
  }
}

object LRUCache {
  def apply(capacity: Int): LRUCache = new LRUCache(capacity)
}
