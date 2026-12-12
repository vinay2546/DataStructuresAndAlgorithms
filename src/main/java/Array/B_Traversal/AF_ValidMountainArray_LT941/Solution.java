package Array.B_Traversal.AF_ValidMountainArray_LT941;

// Placeholder — LeetCode 941: Valid Mountain Array
// Array / Traversal

class Solution {
    public boolean validMountainArray(int[] arr) {
        if(arr.length < 3) return false;
        boolean ismountain = true;
        boolean decreases = false;
        if(arr[0] > arr[1]) return false;
        for(int i =0 ; i<arr.length - 1; i++) {
            if (arr[i + 1] == arr[i]) {
                ismountain = false;
                break;
            }

            if(!decreases && arr[i + 1] < arr[i]) {
                decreases = true;
            }

            if(!decreases){
                if(arr[i + 1] > arr[i]) {
                    continue;
                } else {
                    ismountain = false;
                    break;
                }
            } else {
                if(arr[i + 1] < arr[i]) {
                    continue;
                } else {
                    ismountain = false;
                    break;
                }
            }
        }
        return ismountain && decreases;
    }
}
