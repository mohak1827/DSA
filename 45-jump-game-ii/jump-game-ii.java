class Solution {
    public int jump(int[] nums) {
        int l = 0;
        int r = 0;
        int jumps = 0;
        while(r < nums.length - 1)
        {
            int far = 0;
            for(int idx = l; idx <= r; idx++)
            {
                far = Math.max(far, idx+nums[idx]);
            }
            l = r+1;
            r = far;
            jumps++;
        }
        return jumps;
    }
}