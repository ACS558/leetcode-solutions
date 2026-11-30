/*
 * @lc app=leetcode id=1710 lang=java
 *
 * [1710] Maximum Units on a Truck
 */

// @lc code=start
class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {

        int tU=0;

        Arrays.sort(boxTypes, (a,b)->Integer.compare(b[1],a[1]));

        for(int i=0;i<boxTypes.length;i++){
            if(boxTypes[i][0]<=truckSize){
                tU+=boxTypes[i][0]*boxTypes[i][1];
                truckSize-=boxTypes[i][0];
            }else{
                tU+=truckSize*boxTypes[i][1];
                break;
            }
        }
        return tU;

        
    }
}
// @lc code=end

