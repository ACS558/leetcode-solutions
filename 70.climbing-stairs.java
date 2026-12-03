/*
 * @lc app=leetcode id=70 lang=java
 *
 * [70] Climbing Stairs
 */

// @lc code=start
class Solution {
    public int climbStairs(int n) {

        // if(n==0) return 1;
        // if(n==1) return 1;

        // int left=climbStairs(n-1);
        // int right=climbStairs(n-2);

        // return left+right;

        if (n <= 1) return 1;

        int prev2 = 1;
        int prev1 = 1;

        for (int i = 2; i <= n; i++) {
            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
        
    }
}
// @lc code=end

