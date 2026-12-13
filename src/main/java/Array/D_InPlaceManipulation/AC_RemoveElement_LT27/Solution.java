package Array.D_InPlaceManipulation.AC_RemoveElement_LT27;

// Placeholder — LeetCode 27: Remove Element
// Array / InPlaceManipulation

class Solution {
    public static int removeElement(int[] nums, int val) {
        int j = 0;
        for (int i = 0; i < nums.length; i++){
            if (nums[i] == val){
                continue;
            }
            nums[j++] = nums[i];
        }
        return j;
    }
}
