/*
 * @lc app=leetcode id=125 lang=java
 *
 * [125] Valid Palindrome
 */

// @lc code=start
class Solution {
    public boolean isPalindrome(String s) {

        int l=0, r=s.length()-1;

        while(l<r){
            char left=s.charAt(l);
            char right=s.charAt(r);

            if(!Character.isLetterOrDigit(left)){
                l++;
            }else if(!Character.isLetterOrDigit(right)){
                r--;
            }else{
                if(Character.toLowerCase(left)!=Character.toLowerCase(right)){
                    return false;
                }
                l++;
                r--;
            }
        }
        return true;
        
    }
}
// @lc code=end

