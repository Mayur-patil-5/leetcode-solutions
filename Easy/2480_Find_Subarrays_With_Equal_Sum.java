/*
 * Problem: Find Subarrays With Equal Sum
 * Problem ID: 2480
 * Difficulty: Easy
 * Language: Java
 * Runtime: 1 ms
 * Memory: 42.9 MB
 * Synced From: LeetCode
 * Date: 2026-12-05
 */

class Solution {
    public boolean findSubarrays(int[] nums) {
       HashMap<Integer,Integer> map=new HashMap<>();
       for(int j=0;j<nums.length-1;j++){
         int currsum=nums[j]+nums[j+1];
         if(map.containsKey(currsum)){
        return true;
       }
        map.put(currsum,1);
       }
       return false;    
    }
}