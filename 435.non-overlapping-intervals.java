/*
 * @lc app=leetcode id=435 lang=java
 *
 * [435] Non-overlapping Intervals
 */

// @lc code=start
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a->a[1]));
        int count=1;
        int lastEndTime=intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]>=lastEndTime){
                count+=1;
                lastEndTime=intervals[i][1];
            }
        }
        return intervals.length-count;
        
    }
}
// @lc code=end

