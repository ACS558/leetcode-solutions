/*
 * @lc app=leetcode id=1011 lang=java
 *
 * [1011] Capacity To Ship Packages Within D Days
 */

// @lc code=start
class Solution {
    public int shipWithinDays(int[] weights, int days) {

        // int low=Arrays.stream(weights).max().getAsInt();
        // int high=Arrays.stream(weights).sum();
        int low = 0, high = 0;
        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }


        while(low<=high){
            int mid=low + (high - low) / 2;

            int rdays=computeDays(weights,mid);
            if(rdays<=days){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
        
    }

    private int computeDays(int[] weights, int cap){
        int days=1, load=0;
        for(int i=0;i<weights.length;i++){
            if(load+weights[i]>cap){
                days+=1;
                load=weights[i];
            }else{
                load+=weights[i];
            }
        }
        return days;
    }
}
// @lc code=end

