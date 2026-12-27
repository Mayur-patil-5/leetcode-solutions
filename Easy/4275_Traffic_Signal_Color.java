/*
 * Problem: Traffic Signal Color
 * Problem ID: 4275
 * Difficulty: Easy
 * Language: Java
 * Runtime: 2 ms
 * Memory: 42.8 MB
 * Synced From: LeetCode
 * Date: 2026-12-27
 */

class Solution {
    public String trafficSignal(int timer) {
        String notvalid="Invalid";
        if(timer==0){
            return "Green";
        }
        if(timer==30){
            return "Orange";
        }
        while(timer>30 && timer<=90){
            return "Red";
        }

        return notvalid;
    }
}