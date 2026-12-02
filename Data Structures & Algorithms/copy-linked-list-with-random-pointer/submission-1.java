/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null){
            return null;
        }
        Node temp=head;
        Node dummy=new Node(0);
        Node curr=dummy;
        HashMap<Node,Node> map=new  HashMap<>();
        while(temp!=null){
            curr.next=new Node(temp.val);
            map.put(temp,curr.next);
            temp=temp.next;
            curr=curr.next;
        }
        temp=head;
        dummy=dummy.next;
        curr =dummy;
        Node r;
        int v=0;
         while(temp!=null){
           if(temp.random==null){
            curr.random=null;
           }
           else{
            curr.random=map.get(temp.random);
            
            
           }
           temp=temp.next;
            curr=curr.next;
        }
        return dummy;
    }
}
