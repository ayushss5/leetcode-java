/*
 * @lc app=leetcode id=258 lang=java
 *
 * [258] Add Digits
 */

// @lc code=start
class Solution {
    public int addDigits(int num) {
    int n = num;
    if(num<10){
        return num;
    }
    return addDigits(digitsSum(num));
    }


    private int digitsSum(int n){
        if(n<10){
            return n;
        }
        return n%10+digitsSum(n/10);
    }
}
// @lc code=end

