/*
 * Problem: Intersection of Two Arrays
 * Problem ID: 349
 * Difficulty: Easy
 * Language: Java
 * Runtime: 3 ms
 * Memory: 44.4 MB
 * Synced From: LeetCode
 * Date: 2026-11-29
 */

// class Solution {
//     public int[] intersection(int[] nums1, int[] nums2) {
//        HashSet<Integer> set = new HashSet<>();
//        HashSet<Integer> result = new HashSet<>();
//        for(int i=0;i<nums1.length;i++) {
//        set.add(nums1[i]);
//        for(int i=0;i<nums2.length;i++){
//         if(set.contains(nums2[i])){
//             set.remove(element);
//         }
//        }
//     }
//     }
// }


import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        // Step 1: Add nums1 elements
        for(int i = 0; i < nums1.length; i++) {
            set.add(nums1[i]);
        }

        // Step 2: Check nums2 elements
        for(int i = 0; i < nums2.length; i++) {

            if(set.contains(nums2[i])) {
                result.add(nums2[i]);
                set.remove(nums2[i]);
            }
        }

        // Step 3: Convert HashSet into int[]
        int[] ans = new int[result.size()];

        int i = 0;
        for(int num : result) {
            ans[i] = num;
            i++;
        }

        return ans;
    }
}
