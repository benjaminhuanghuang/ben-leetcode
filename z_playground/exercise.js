/**
 * Definition for a binary tree node.
 * function TreeNode(val, left, right) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.left = (left===undefined ? null : left)
 *     this.right = (right===undefined ? null : right)
 * }
 */
/**
 * @param {TreeNode} root
 * @return {number}
 */
function maxPathSum(root) {
  let max = -Infinity;

  const dfs = (node) => {
    if (node === null) return 0;

    const leftGain = Math.max(dfs(node.left), 0);
    const rightGain = Math.max(dfs(node.right), 0);

    max = Math.max(max, node.val + leftGain + rightGain);

    return node.val + Math.max(leftGain, rightGain);
  };

  dfs(root);

  return max;
}
