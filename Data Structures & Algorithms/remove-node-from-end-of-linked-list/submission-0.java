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
        ListNode temp = head;
        int size = 1;
        while(temp.next!=null){
            size++;
            temp= temp.next;
        }
        int count = size-n;
        ListNode temp1 = head;
        if(count==0) return head.next;
        for(int i=0;i<count-1;i++){
            temp1 = temp1.next;
        }
        temp1.next = temp1.next.next;
        return head;

    }
}
