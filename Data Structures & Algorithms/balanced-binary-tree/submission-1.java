
/*
 * Definition for a binary tree node.
 * class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) { ... }
 * }
 */
class Solution {
    public boolean isBalanced(TreeNode root) {
        // Write your code here
        return solve(root) != -1;
    }
    private static int solve(TreeNode root) {
        if(root == null) {
            return 0;
        }
        int left = solve(root.left);
        if(left == -1) {
            return -1;
        }
        int right = solve(root.right);
        if(right == -1) {
            return -1;
        }
        if(Math.abs(right - left) > 1) {
            return -1;
        }
        return 1 + Math.max(solve(root.left), solve(root.right));
    }
}
