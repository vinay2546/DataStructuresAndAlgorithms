package Array.D_InPlaceManipulation.AA_RemoveDuplicatesFromSortedArray_LT26;

// Placeholder — LeetCode 26: Remove Duplicates From Sorted Array
// Array / InPlaceManipulation

class Solution {
    public int removeDuplicates(int[] nums) {
        int j = 1;
        for (int i = 1; i < nums.length; i++) {
            if(nums[i] != nums[j - 1]){
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }
}
