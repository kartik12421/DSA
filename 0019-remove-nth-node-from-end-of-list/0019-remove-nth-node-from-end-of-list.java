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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null) {
            return null;
        }
        if (head.next == null && n == 1) {
            return null;
        }

        // 1. Compute size
        int size = 0;
        ListNode curr = head;
        while (curr != null) {
            curr = curr.next;
            size++;
        }

        // 2. Removing the head node
        if (n == size) {
            return head.next;
        }

        // 3. Stop at the node JUST BEFORE the target node
        int stepsToPrev = size - n - 1;
        ListNode prev = head;
        for (int i = 0; i < stepsToPrev; i++) {
            prev = prev.next;
        }

        prev.next = prev.next.next;
        return head;
    }
}