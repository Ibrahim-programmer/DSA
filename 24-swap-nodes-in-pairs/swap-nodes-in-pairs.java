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
    public ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode l1 = head;
        ListNode l2 = l1.next;
        ListNode h2 = l2;
        while(l2!= null && l2.next != null){
            l1.next = l2.next;
            l2.next = l2.next.next;
            l1 = l1.next;
            l2 = l2.next;
        }
        l1.next = null;
        // l2.next = null;
        l1 = head;
        l2 = h2;
        ListNode t = null;
        while(l2!= null && l1 != null){
            t = l2.next;
            l2.next = l1;
            if(t == null) break;
            l1 = l1.next;
            l2.next.next = t;
            l2 = t;
        }
        return h2;

        
        
        
    }
}