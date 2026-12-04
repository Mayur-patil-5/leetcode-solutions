/*
 * Problem: First Matching Character From Both Ends
 * Problem ID: 4264
 * Difficulty: Easy
 * Language: Java
 * Runtime: 1 ms
 * Memory: 43.2 MB
 * Synced From: LeetCode
 * Date: 2026-12-04
 */

class Solution {
    public int firstMatchingIndex(String s) {
        int n =s.length();
        for(int i=0;i<n;i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                return i;
            }
        }
        return -1;
    }
}