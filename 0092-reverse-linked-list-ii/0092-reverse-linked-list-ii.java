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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode t=head;
        ListNode before=null;
        int pos=1;
        if(head==null){
            return null;
        }
        if(left==right){
            return head;
        }
        int times=left;
        while(pos<left){
            
                before=t;
                t=t.next;
                pos++;
                continue;

            

        }
         ListNode curr=t;
       ListNode prev=null;
        int time=right-left+1;
        while(time!=0){
        ListNode temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
            time--;
        }
                t.next=curr;

        if(before==null){
            return prev;
        }
                before.next = prev;


        return head;
    }
}