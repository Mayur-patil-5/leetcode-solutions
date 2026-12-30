/*
 * Problem: Kth Distinct String in an Array
 * Problem ID: 2163
 * Difficulty: Easy
 * Language: Java
 * Runtime: 6 ms
 * Memory: 46.1 MB
 * Synced From: LeetCode
 * Date: 2026-12-30
 */

class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String s:arr){
        map.put(s,map.getOrDefault(s,0)+1);
    }
    for (String s:arr){
    if(map.get(s)==1){
        k--;
         if(k==0){
                    return s;
                }
    }
    }
    return "";
    }
}