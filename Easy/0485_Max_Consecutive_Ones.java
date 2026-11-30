/*
 * Problem: Max Consecutive Ones
 * Problem ID: 485
 * Difficulty: Easy
 * Language: Java
 * Runtime: 3 ms
 * Memory: 51.9 MB
 * Synced From: LeetCode
 * Date: 2026-11-30
 */

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int n=nums.length-1;
        int max=0;
        for(int i=0;i<=n;i++){
            if(nums[i]==1){
                count++;
                max=Math.max(max,count);
            }else{
                count=0;
            }
        }
        return max;
    }
}