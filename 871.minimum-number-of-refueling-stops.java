/*
 * @lc app=leetcode id=871 lang=java
 *
 * [871] Minimum Number of Refueling Stops
 */

// @lc code=start
class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {

        PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Collections.reverseOrder());

        int maxReach=startFuel;
        int stops=0,i=0, n=stations.length;

        while(maxReach<target){
            while(i<n && stations[i][0]<=maxReach){
                maxHeap.offer(stations[i++][1]);
            }
            if(maxHeap.isEmpty()) return -1;

            maxReach+=maxHeap.poll();
            stops++;
        }
        return stops;
        
    }
}
// @lc code=end

