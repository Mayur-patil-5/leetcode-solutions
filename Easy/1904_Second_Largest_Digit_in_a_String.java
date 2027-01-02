/*
 * Problem: Second Largest Digit in a String
 * Problem ID: 1904
 * Difficulty: Easy
 * Language: Java
 * Runtime: 2 ms
 * Memory: 43.3 MB
 * Synced From: LeetCode
 * Date: 2027-01-02
 */

class Solution {
    public int secondHighest(String s) {
        int first=-1;
        int sec=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!Character.isDigit(ch)) continue;   //skipping the alphabets
            int d=ch-'0';
            if(d>first){
                sec=first;
                first=d;
            }else if(d<first && d>sec){
                sec=d;
            }
        }
        return sec;
    }
} 

//do variable travising first ko second banav and return second 