class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode left = head;
        ListNode right = head;
        ListNode res = null;
        ListNode prevleft = null;

        if(head == null || head.next == null){
            return head;
        }

        while(true){
            right = left;

            for(int i = 0; i < 1; i++){
                if(right == null){
                    break;
                }
                right = right.next;
            }

            if(right != null){
                ListNode nextleft = right.next;
                ListNode curr = left;
                ListNode prev = null;

                for(int i = 0; i < 2; i++){
                    ListNode nxt = curr.next;
                    curr.next = prev;
                    prev = curr;
                    curr = nxt;
                }

                left.next = nextleft;

                if(prevleft != null){
                    prevleft.next = right;
                }
                else{
                    res = right;
                }

                prevleft = left;
                left = nextleft;
            }
            else{
                break;
            }
        }

        return res;
    }
}