/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int goodNodes(TreeNode root) {
        return dfs(root, root.val);          // root is always good (nothing above it)
    }

    private int dfs(TreeNode node, int maxSoFar) {
        if (node == null) return 0;

        int count = (node.val >= maxSoFar) ? 1 : 0;   // is this node good?
        int newMax = Math.max(maxSoFar, node.val);    // update the notepad

        return count
             + dfs(node.left, newMax)
             + dfs(node.right, newMax);
    }
}