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
    public ListNode reverseList(ListNode head) {
       if(head==null){
        return null;
       }
        ListNode nex=head.next;
           ListNode prev=head;
           ListNode curr=nex;
        while(true){
            curr=nex;
           if(curr==null){
            head.next=null;
           return prev; 
           }
           nex=nex.next;
           curr.next=prev;
           prev=curr;
           
        }
    }
}
