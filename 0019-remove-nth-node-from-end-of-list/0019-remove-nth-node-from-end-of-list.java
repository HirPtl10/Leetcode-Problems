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
        int count = 1;
        ListNode temp = head;
        while(temp.next != null) {
            temp = temp.next;
            count++;
        }

        n = count - n;

        if(n == 0) {
            return head.next;
        }
        
        temp = head;
        ListNode prev = null;
        while(temp != null) {
            if(n == 0) {
                prev.next = temp.next;
                temp.next = null;
                break;
            }

            prev = temp;
            temp = temp.next;
            n--;
        }

        return head;
    }
}