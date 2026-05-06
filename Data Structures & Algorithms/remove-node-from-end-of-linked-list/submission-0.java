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

        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode slow_pointer = dummy;
        ListNode fast_pointer = dummy;

        for(int i =0 ;i<= n ; i++){
            fast_pointer = fast_pointer.next;
        } 

        while(fast_pointer != null){
            slow_pointer = slow_pointer.next;
            fast_pointer = fast_pointer.next;
        }

        slow_pointer.next = slow_pointer.next.next;

        return dummy.next;

    }
}
