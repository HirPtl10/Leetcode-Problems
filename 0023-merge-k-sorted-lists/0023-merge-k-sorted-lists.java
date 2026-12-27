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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        for(ListNode list: lists) {
            ListNode head = list;
            while(head != null) {
                pq.add(head);
                head = head.next;
            }
        }

        if(pq.isEmpty()) return null;
        ListNode head = new ListNode(pq.remove().val, null);
        ListNode prev = head;

        while(!pq.isEmpty()) {
            ListNode newNode = new ListNode(pq.remove().val, null);
            prev.next = newNode;
            prev = newNode;
        }

        return head;
    }
}