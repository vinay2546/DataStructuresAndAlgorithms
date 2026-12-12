package Array.C_BasicSearching.AG_FindTheDistanceValueBetweenTwoArrays_LT1385;

// Placeholder — LeetCode 1385: Find The Distance Value Between Two Arrays
// Array / BasicSearching

class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int total = 0;
        for (int x : arr1) {
            boolean far = true;
            for (int y : arr2) {
                if (Math.abs(x - y) <= d) {
                    far = false;
                    break;
                }
            }
            if (far)
                total++;
        }
        return total;
    }
}