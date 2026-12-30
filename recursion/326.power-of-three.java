/*
 * @lc app=leetcode id=326 lang=java
 *
 * [326] Power of Three
 */

// @lc code=start
class Solution {
    public boolean isPowerOfThree(int n) {
        if(n==1){
            return true;
        }
        if(n==0){
            return false;
        }
        if(n%3==0){
            return isPowerOfThree(n/3);
        }
        if(n%3!=0){
            return false;
        }
        return true;
    }
}
// @lc code=end

