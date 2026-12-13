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
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        sum(root);
        return max;
    }
    public int sum(TreeNode root)
    {
        if(root == null) return 0;
        int ls = Math.max(0,sum(root.left));
        int rs = Math.max(0,sum(root.right));
        int ans = root.val+ls+rs;
        max = Math.max(ans, max);
        return root.val + Math.max(rs,ls);
    }
}