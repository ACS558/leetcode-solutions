/*
 * @lc app=leetcode id=875 lang=java
 *
 * [875] Koko Eating Bananas
 */

// @lc code=start
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int low=1;

        //int high=Arrays.stream(piles).max().getAsInt();
int high=0;
        for(int pile:piles){
            high=Math.max(high,pile);
        }

        while(low<=high){


            int mid=low + (high - low) / 2;
            long totalHrs=computeBananas(piles,mid);

            if(totalHrs<=h){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
        
    }
    private long computeBananas(int[] piles, int k){
        long totalHrs=0;
        for(int i=0;i<piles.length;i++){
            totalHrs += (long) Math.ceil((double) piles[i] / k);
        }
        return totalHrs;
    }
}
// @lc code=end

