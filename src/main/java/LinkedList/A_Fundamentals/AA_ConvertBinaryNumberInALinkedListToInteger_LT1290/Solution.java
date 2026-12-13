package LinkedList.A_Fundamentals.AA_ConvertBinaryNumberInALinkedListToInteger_LT1290;

// Placeholder — LeetCode 1290: ConvertBinaryNumberInALinkedListToInteger
// LinkedList / Fundamentals

import LinkedList.ListNode;

class Solution {
    public int getDecimalValue(ListNode head) {
        int res = 0;
        while (head != null) {
            res = res * 2 + head.val;
            head = head.next;
        }
        return res;
    }
}
