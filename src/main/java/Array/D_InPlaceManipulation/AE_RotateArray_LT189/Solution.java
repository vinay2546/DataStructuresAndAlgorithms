package Array.D_InPlaceManipulation.AE_RotateArray_LT189;

// Placeholder — LeetCode 189: Rotate Array
// Array / InPlaceManipulation

class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        int[] rotated = new int[n];

        for (int i = 0; i < n; i++) {
            rotated[(i + k) % n] = nums[i];
        }

        for (int i = 0; i < n; i++) {
            nums[i] = rotated[i];
        }
    }
}
