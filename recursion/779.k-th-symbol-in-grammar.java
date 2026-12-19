/*
 * @lc app=leetcode id=779 lang=java
 *
 * [779] K-th Symbol in Grammar
 */

// @lc code=start
class Solution {
    public int kthGrammar(int n, int k) {
        if(k==1){
            return 0;
        }
        int parent = kthGrammar(n-1,(k+1)/2);
        if(k%2==0){
            return 1-parent;
        }
        else{
            return parent;
        }
    }
}
// @lc code=end

