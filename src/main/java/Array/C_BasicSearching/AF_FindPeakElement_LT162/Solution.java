package Array.C_BasicSearching.AF_FindPeakElement_LT162;

// Placeholder — LeetCode 162: Find Peak Element
// Array / BasicSearching

class Solution {
    public int findPeakElement(int[] nums) {
        int i = 1;
        if (nums.length == 1)
            return 0;

        int n = nums.length;

        if (nums[0] > nums[1])
            return 0;
        if (nums[n - 1] > nums[n - 2])
            return n - 1;

        while (i < nums.length - 1) {
            if (nums[i] > nums[i + 1])
                return i;
            i++;
        }
        return 0;
    }
}
