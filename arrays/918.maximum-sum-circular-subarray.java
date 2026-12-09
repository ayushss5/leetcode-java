/*
 * @lc app=leetcode id=918 lang=java
 *
 * [918] Maximum Sum Circular Subarray
 */

// @lc code=start
class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxs=Integer.MIN_VALUE;
        int mins=Integer.MAX_VALUE;
        int csMax=0;
        int csMin=0;
        int ts=0;
        for(int i=0; i<nums.length;i++){
            ts+=nums[i];
            csMin+=nums[i];
            mins= Math.min(csMin,mins);
            if(csMin>0){
                csMin=0;
            }
        }
        for(int i=0;i<nums.length;i++){
            csMax+=nums[i];
            maxs=Math.max(csMax,maxs);
            if(csMax<0){
                csMax=0;
            }
        }
        if (maxs < 0) {
            return maxs;
        }
        int circularMax = ts - mins;
        if(circularMax>maxs){
            return circularMax;
        }
        else{
            return maxs;
        }

    }
}
// @lc code=end

