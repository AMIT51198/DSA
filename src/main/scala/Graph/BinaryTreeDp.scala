package Graph

class BinaryTreeDp {
  class TreeNode(_value: Int = 0, _left: TreeNode = null, _right: TreeNode = null) {
    var value: Int = _value
    var left: TreeNode = _left
    var right: TreeNode = _right
  }

  private case class PathAndNode(pathSum: Int = Int.MinValue, ansInTheCurrentRoot: Int = Int.MinValue)

  private def dfs(root: TreeNode): PathAndNode = {
    val currNode = root.value

    val leftAns =
      if (root.left != null) {
        dfs(root.left)
      } else {
        PathAndNode()
      }

    val rightAns =
      if (root.right != null) {
        dfs(root.right)
      } else {
        PathAndNode()
      }

    val currPathSum = currNode.max(leftAns.pathSum + currNode).max(rightAns.pathSum + currNode)
    val ansInTheCurrentRoot =
      currPathSum.max(leftAns.pathSum + rightAns.pathSum + currNode)
        .max(leftAns.ansInTheCurrentRoot)
        .max(rightAns.ansInTheCurrentRoot)

    PathAndNode(currPathSum, ansInTheCurrentRoot)
  }

  def maxPathSum(root: TreeNode): Int = {
    val ansForRoot = dfs(root)
    ansForRoot.ansInTheCurrentRoot
  }
}
