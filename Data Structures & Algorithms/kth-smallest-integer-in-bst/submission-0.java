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
    public int kthSmallest(TreeNode root, int k) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = root;

        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {          // dive left as far as possible
                stack.push(cur);
                cur = cur.left;
            }

            cur = stack.pop();             // next smallest value
            k--;
            if (k == 0) return cur.val;    // this is the kth smallest

            cur = cur.right;               // then explore the right side
        }
        return -1;                         // never reached, k is always valid
    }
}