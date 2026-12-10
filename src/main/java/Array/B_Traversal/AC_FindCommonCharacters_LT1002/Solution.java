package Array.B_Traversal.AC_FindCommonCharacters_LT1002;

// Placeholder — LeetCode 1002: Find Common Characters
// Array / Traversal

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<String> commonChars(String[] words) {
        int[] common=new int[26];
        Arrays.fill(common,Integer.MAX_VALUE);
        for(String word:words)
        {
            int[] count=new int[26];
            for(char ch:word.toCharArray())
            {
                count[ch-'a']++;
            }
            for(int i=0;i<26;i++)
            {
                common[i]=Math.min(common[i],count[i]);
            }
        }
        List<String> l=new ArrayList<>();
        for(int i=0;i<26;i++)
        {
            for(int j=0;j<common[i];j++)
            {
                l.add(String.valueOf((char)(i+'a')));
            }
        }
        return l;
    }
}
