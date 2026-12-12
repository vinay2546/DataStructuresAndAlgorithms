package Array.C_BasicSearching.AB_ContainsDuplicate_LT217;

// Placeholder — LeetCode 217: Contains Duplicate
// Array / BasicSearching

import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int n : nums)
            if(!set.add(n))
                return true;

        return false;
    }
}
