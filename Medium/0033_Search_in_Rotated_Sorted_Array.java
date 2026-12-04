/*
 * Problem: Search in Rotated Sorted Array
 * Problem ID: 33
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * Synced From: LeetCode
 * Date: 2026-12-04
 */

class Solution {
    public int search(int[] nums, int target) {
      for(int i=0;i<nums.length;i++){
        if(nums[i]==target){
            return i;
        }
      }
      return -1;
    }
}