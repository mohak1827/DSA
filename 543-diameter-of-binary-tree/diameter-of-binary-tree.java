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
    int max = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        hgt(root);
        return max;
    }
    public int hgt(TreeNode root)
    {
        if(root == null) return 0;
        int lh = hgt(root.left);
        int rh = hgt(root.right);
        max = Math.max(max, lh+rh);
        return 1 + Math.max(lh,rh);
    }
}