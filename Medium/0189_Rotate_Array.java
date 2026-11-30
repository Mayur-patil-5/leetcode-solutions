/*
 * Problem: Rotate Array
 * Problem ID: 189
 * Difficulty: Medium
 * Language: Java
 * Runtime: 5 ms
 * Memory: 268 MB
 * Synced From: LeetCode
 * Date: 2026-11-30
 */

class Solution {
    public void rotate(int[] nums, int k) {
      int n=nums.length-1;
      k=k%nums.length;
      reverse(nums,0,n-k);
      reverse(nums,n-k+1,n);
      reverse(nums,0,n);
    }
    public void reverse(int[] nums,int start,int end){
        while(start<end){
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;
            end--;
        }
    }
}