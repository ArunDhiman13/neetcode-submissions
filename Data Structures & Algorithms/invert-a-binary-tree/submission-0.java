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
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;   // nothing to invert

        TreeNode temp = root.left;       // swap the two children
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);           // fix the left subtree
        invertTree(root.right);          // fix the right subtree

        return root;
    }
}