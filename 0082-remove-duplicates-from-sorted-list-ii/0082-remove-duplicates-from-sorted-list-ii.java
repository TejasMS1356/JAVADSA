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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(-1);
ListNode tail = dummy;
ListNode temp=head;
while(temp!=null){
    if(temp.next==null || temp.val!=temp.next.val){
        tail.next = new ListNode(temp.val);
        tail=tail.next;
        temp=temp.next;

    }
    else{
        int dup=temp.val;
        while(temp!=null && temp.val==dup){
            temp=temp.next;
        }
        
    }
}
  return dummy.next;      
    }
}