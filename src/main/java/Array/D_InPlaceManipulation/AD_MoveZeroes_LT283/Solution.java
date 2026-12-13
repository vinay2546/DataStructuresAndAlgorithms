package Array.D_InPlaceManipulation.AD_MoveZeroes_LT283;

// Placeholder — LeetCode 283: Move Zeroes
// Array / InPlaceManipulation

class Solution {
    public void moveZeroes(int[] nums) {
        int j =0;
        for(int i =0; i < nums.length; i++) {
            if(nums[i] != 0) {
                int swap = nums[i];
                nums[i] = nums[j];
                nums[j++] = swap;
            }
        }
    }
}
