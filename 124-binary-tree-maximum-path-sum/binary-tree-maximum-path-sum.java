class Solution {
    int max = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        // max = Integer.MIN_VALUE;

        if(root == null) return 0;

        findMax(root);
        return max;
    }

    public void findMax(TreeNode root) {
        if(root == null) return;

        int ls = sum(root.left);
        int rs = sum(root.right);

        max = Math.max(max, root.val + Math.max(0, ls) + Math.max(0, rs));

        findMax(root.left);
        findMax(root.right);
    }

    public int sum(TreeNode root) {
        if(root == null) return 0;

        int ls = sum(root.left);
        int rs = sum(root.right);

        return root.val + Math.max(0, Math.max(ls, rs));
    }
}