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
       int count=0;
        for(ListNode temp=head;temp!=null;temp=temp.next){
            count++;
        }
        ListNode res=head;
        ListNode temp=head;
         ListNode curr=temp;
         ListNode prevtail=null;
            ListNode prev=null; 
        for(int i=0;i<count/k;i++){
              
       
       
            
            for(int j=0;j<k;j++){
               ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
            
            

            }
            if(temp==head){
                res=prev;
            }
            else{
                prevtail.next=prev;
            }
            prevtail=temp;
            temp=curr;
            prev=null;

        }
        temp=res;
       for(int i=1;i<count/k*k;i++){
        temp=temp.next;

       }
       temp.next=curr;

        
      return res;  
    }
}
