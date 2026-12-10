package Array.B_Traversal.AD_FindWordsThatCanBeFormedByCharacters_LT1160;

// Placeholder — LeetCode 1160: Find Words That Can Be Formed By Characters
// Array / Traversal

class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] freq = new int[26];
        for(char c: chars.toCharArray()){
            freq[c - 'a']++;
        }

        int sum = 0;

        for(String word: words) {
            int[] wordfreq = new int[26];
            for(char c: word.toCharArray()){
                wordfreq[c - 'a']++;
            }
            boolean canbeformed = true;
            for(int i = 0; i < 26; i++){
                if(freq[i] < wordfreq[i]) {
                    canbeformed = false;
                    break;
                }
            }
            if(canbeformed) sum += word.length();
        }
        return sum;
    }
}
