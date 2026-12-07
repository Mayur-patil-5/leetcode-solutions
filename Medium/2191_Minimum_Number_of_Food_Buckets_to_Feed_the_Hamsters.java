/*
 * Problem: Minimum Number of Food Buckets to Feed the Hamsters
 * Problem ID: 2191
 * Difficulty: Medium
 * Language: Java
 * Runtime: 5 ms
 * Memory: 46 MB
 * Synced From: LeetCode
 * Date: 2026-12-07
 */

class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int food=0;
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)=='H'){
                if( ((i+1)<n) && hamsters.charAt(i+1)=='.'){
                    food++;
                    i+=2;;
                }else if((i-1>=0) && hamsters.charAt(i-1)=='.'){ //i-1>=0 first index validate dekh i=0 -1>=0 false;
                    food++;
                }else{
                    return -1;
                }
            }
        }
        return food;
    }
}