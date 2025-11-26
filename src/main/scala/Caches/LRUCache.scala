package Caches

import scala.collection.mutable

class LRUCache(capacity: Int) {
  case class Node(var key: Int,var value: Int, var next: Option[Node] = None, var prev: Option[Node] = None)

  private val map: mutable.Map[Int, Node] = mutable.Map.empty
  private var headNode: Option[Node] = None
  private var tailNode: Option[Node] = None

  private def remove(node: Node): Unit = {

    // FIX: Clear stale links after adjusting pointers
    node.prev match
      case Some(prevNode) =>
        prevNode.next = node.next
      case None =>
        headNode = node.next

    node.next match
      case Some(nextNode) =>
        nextNode.prev = node.prev
      case None =>
        tailNode = node.prev

    // FIX: Clear removed node's pointers
//    node.next = None
//    node.prev = None

    // FIX: Do NOT remove from map in get(), remove only during eviction.
    map.remove(node.key)
  }

  private def addInFront(node: Node): Unit = {

    // FIX: Always reset pointers before inserting
    node.next = headNode
    node.prev = None

    // FIX: If existing head exists, fix its prev
    headNode.foreach(_.prev = Some(node))

    headNode = Some(node)

    if (tailNode.isEmpty) {
      tailNode = Some(node)
    }

    map(node.key) = node
  }

  def get(key: Int): Int = {
    map.get(key) match
      case Some(node) =>
        remove(node)
        addInFront(node)
        node.value
      case None =>
        -1
  }

  def put(key: Int, value: Int): Unit = {

    map.get(key) match
      case Some(existingNode) =>
        // FIX: Update the existing node instead of creating a new one
        existingNode.value = value
        remove(existingNode)
        addInFront(existingNode)

      case None =>
        val newNode = Node(key, value)
        addInFront(newNode)

    // Eviction
    if (map.size > capacity) {
      tailNode.foreach { tail =>
        remove(tail) // FIX: remove evicted node properly
      }
    }
  }

  def getHead: Int = headNode.map(_.key).getOrElse(-1)
  def getTail: Int = tailNode.map(_.key).getOrElse(-1)
}
