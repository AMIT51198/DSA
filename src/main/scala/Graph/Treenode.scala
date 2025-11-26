package Graph

class Treenode {

  class TreeNode(_value: Int = 0, _left: TreeNode = null, _right: TreeNode = null) {
    var value: Int = _value
    var left: TreeNode = _left
    var right: TreeNode = _right
  }

  private def dfs(root: TreeNode, currAns: String): Int = {
    val strTillNow = currAns + root.value.toString
    if (root.left != null || root.right != null) {
      val leftAns =
        if (root.left != null) {
          dfs(root.left, strTillNow)
        } else {
          0
        }

      val rightAns =
        if (root.right != null) {
          dfs(root.right, strTillNow)
        } else {
          0
        }

      rightAns + leftAns
    } else {
      strTillNow.toInt
    }
  }

  def sumNumbers(root: TreeNode): Int = {
    dfs(root, "")
  }
}
