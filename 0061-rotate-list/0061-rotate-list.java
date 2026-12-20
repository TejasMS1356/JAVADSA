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
        ListNode temp=head;
        if(head==null || head.next==null){
            return head;
        }
        int count=1;
        while(temp.next!=null){
            temp=temp.next;
            count++;
        }
        k=k%count;
        if(k==0){
            return head;
        }

        int c=count-k;
        ListNode t=head;
        for (int i = 1; i < c; i++) {
            t = t.next;
        }
        temp.next=head;
        ListNode res=t.next;
        t.next=null;
        return res;
    }
}