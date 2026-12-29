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
        ListNode temp = head;
        int n = 0;

        while (temp != null) {
            n++;
            temp = temp.next;
        }

        if (n < k)
            return head;

        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode prev = null;
        ListNode next = null;

        int i = 0;
        while (i < k) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            i++;
        }

        dummy.next = prev;
        head.next = curr;
        ListNode groupPrev = head;

        for (i = k; i + k <= n; i += k) {
            ListNode groupHead = curr;

            for (int j = 0; j < k; j++) {
                curr = curr.next;
            }

            ListNode reversed = rev(groupHead, k);

            groupPrev.next = reversed;
            groupHead.next = curr;

            groupPrev = groupHead;
        }

        return dummy.next;
    }

    ListNode rev(ListNode curr, int k) {
        int j = 0;
        ListNode next = null;
        ListNode prev = null;
        while (j < k) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            j++;
        }

        return prev;
    }
}