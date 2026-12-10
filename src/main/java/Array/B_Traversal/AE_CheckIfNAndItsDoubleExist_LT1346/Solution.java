package Array.B_Traversal.AE_CheckIfNAndItsDoubleExist_LT1346;

// Placeholder — LeetCode 1346: Check If NAnd Its Double Exist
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
