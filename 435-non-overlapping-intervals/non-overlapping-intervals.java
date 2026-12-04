class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int cnt = 0;
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[1],b[1]));
        int li = Integer.MIN_VALUE;
        for(int i = 0; i < intervals.length; i++)
        {
            if(intervals[i][0] >= li)
            {
                cnt++;
                li = intervals[i][1];
            }
        }
        return intervals.length-cnt;
    }
}