package Array.C_BasicSearching.AD_SearchA2DMatrix_LT74;

// Placeholder — LeetCode 74: Search A2DMatrix
// Array / BasicSearching

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int start = 0, end = m * n - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            int row = mid / n;
            int col = mid % n;

            if (matrix[row][col] == target)
                return true;
            else if (matrix[row][col] < target)
                start = mid + 1;
            else
                end = mid - 1;

        }
        return false;
    }
}