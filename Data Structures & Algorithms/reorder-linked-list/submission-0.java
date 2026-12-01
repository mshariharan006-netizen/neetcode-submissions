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
    public void reorderList(ListNode head) {
        if (head==null|| head.next==null)
        return ;
        int count=0;
        ListNode temp=head;
        while(temp!=null){
            temp=temp.next;
            count++;
        }
        temp=head;
        for(int i=0;i<(count-1)/2;i++){
              temp=temp.next;
        }
         
      ListNode prev=null;
      
           
           ListNode curr=temp.next;
           temp.next=null;
        while(curr!=null){
            
           
           ListNode nex=curr.next;
           curr.next=prev;
           prev=curr;
           curr=nex;
           
           
        }
        temp=head;
        
        while(prev!=null){
        ListNode f_next=temp.next;
        ListNode s_next=prev.next;
          temp.next=prev;
          prev.next=f_next;
          temp=f_next;
          prev=s_next;
         
        }
        if((count-1)%2==0){
            temp.next=null;
        }


    }
}
