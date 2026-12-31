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
    public ListNode insertionSortList(ListNode head) {
        if(head.next == null) return head;
        ListNode t = head.next;
        ListNode p = head;
        while(t != null && t.val >= p.val){
            p = t;
            t = t.next;
        }
        while(t != null){
            p.next = t.next;
            ListNode pt = t;
            if(head.val > t.val){
                t.next = head;
                head = t;
            }
            else{
                ListNode temp = head;
                while(temp.next != null && temp.next.val <= t.val){
                    temp = temp.next;
                }
                t.next = temp.next;
                temp.next = t;
            }
            t = p.next;
            if(t == pt){
                t = t.next;
                p = p.next;
            }
        }
        return head;
    }
}