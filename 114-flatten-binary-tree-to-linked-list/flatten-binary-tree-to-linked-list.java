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
    TreeNode tmp;
    public void flatten(TreeNode root) {
        if(root == null)
        {
            return;
        }
        TreeNode dummy = new TreeNode(0);
        tmp = dummy;
        solve(root);
    }
    public void solve(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        TreeNode left = root.left;
        TreeNode right = root.right;

        tmp.right = root;
        tmp.left = null;
        tmp = root;

        solve(left);
        solve(right);
    }
}