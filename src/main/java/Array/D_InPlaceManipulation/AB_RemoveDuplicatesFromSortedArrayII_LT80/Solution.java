package Array.D_InPlaceManipulation.AB_RemoveDuplicatesFromSortedArrayII_LT80;

// Placeholder — LeetCode 80: Remove Duplicates From Sorted Array II
// Array / InPlaceManipulation

class Solution {
    public int removeDuplicates(int[] nums) {
        int k = 2;

        for (int i = 2; i < nums.length; i++) {
            if (nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }
}