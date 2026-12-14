class Solution {
    public int climbStairs(int n) {
        if(n <= 1) return 1;
        int prev = 1;
        int curr = 1;
        int res = -1;
        for(int i = 2; i <= n; i++)
        {
            res = prev + curr;
            prev = curr;
            curr = res;
        }
        return res;
    }
}