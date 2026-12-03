/*
 * @lc app=leetcode id=1482 lang=java
 *
 * [1482] Minimum Number of Days to Make m Bouquets
 */

// @lc code=start
class Solution {
    public int minDays(int[] bloomDay, int m, int k) {

        if ((long) bloomDay.length < (long) m * k) {
    return -1;
}

        // int low=Arrays.stream(bloomDay).min().getAsInt();
        // int high=Arrays.stream(bloomDay).max().getAsInt();

        int low=0,high=0;

        for(int bloom:bloomDay){
            low=Math.min(low,bloom);
            high=Math.max(high,bloom);
        }

        while(low<=high){
            int mid=low+(high-low)/2;

            if(possibleDay(bloomDay,mid,m,k)){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
        

    }

    private boolean possibleDay(int[] bloomDay, int day, int m, int k){

        int count=0,nFB=0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=day){
                count+=1;
            }else{
                nFB+=count/k;
                count=0;
            }
        }
            nFB+=count/k;
        if(nFB>=m){
            return true;

        }
        else{
            return false;
        }
        // int count=0,bouquets=0;
        // for (int bloom : bloomDay) {
        //     if (bloom <= day) {
        //         count++;

        //         if (count == k) {
        //             bouquets++;
        //             count = 0;
        //         }

        //         if (bouquets >= m) return true;

        //     } else {
        //         count = 0;
        //     }
        // }

        // return false;
    }
}
// @lc code=end

