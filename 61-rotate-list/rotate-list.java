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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null){
            return head;
        }

        int len=1;

        ListNode last = head;
        while(last.next!=null){
            last=last.next;
            len++;
        }

        
        k=k%len;
        if(k==0){
            return head;
        }


        ListNode lastNode;
        for(int i=0; i<k; i++){
            ListNode temp = head;
            while(temp.next.next!=null){
                temp=temp.next;
            }
            lastNode=temp.next;
            temp.next=null;
            lastNode.next=head;
            head=lastNode;
        }
        return head;
    }
}