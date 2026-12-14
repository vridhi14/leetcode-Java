/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */


class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode curr = head;
        ListNode prev = null;
        ListNode kth = head;

        // Check whether k nodes are available
        for (int i = 0; i < k; i++) {
            if (kth == null) {
                return head;
            }
            kth = kth.next;
        }

        // Save the remaining list
        ListNode nextGroup = kth;

        // Reverse current group
        while (curr != nextGroup) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Connect remaining groups
        head.next = reverseKGroup(nextGroup, k);

        return prev;
    }
}

