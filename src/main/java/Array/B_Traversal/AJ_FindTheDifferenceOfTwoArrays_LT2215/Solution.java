package Array.B_Traversal.AJ_FindTheDifferenceOfTwoArrays_LT2215;

// Placeholder — LeetCode 2215: Find The Difference Of Two Arrays
// Array / Traversal

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashSet<Integer> s1=new HashSet<>();
        HashSet<Integer> s2=new HashSet<>();

        for(int i=0;i<nums1.length;i++){
            s1.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++){
            s2.add(nums2[i]);
        }

        List<Integer> l1=new ArrayList<>();
        List<Integer> l2=new ArrayList<>();

        for(int num: s1){
            if(!s2.contains(num)){
                l1.add(num);
            }
        }
        for(int num: s2){
            if(!s1.contains(num)){
                l2.add(num);
            }
        }
        return Arrays.asList(l1, l2);

    }
}
