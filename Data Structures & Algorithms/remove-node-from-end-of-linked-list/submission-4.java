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

        int l=0;
        ListNode tb= head;
        while(tb!=null){
            l++;
            tb =tb.next;
        }

        if(l==n){
            return head.next;
        }

        tb=head;
        for(int i=1; i<l-n; i++){
         tb=tb.next;
        }

        tb.next=tb.next.next;
        return head;

    }
}
