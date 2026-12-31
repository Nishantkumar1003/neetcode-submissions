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
    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode current = head;
        while(current!=null){
            ListNode next = current.next;
            current.next = prev;
            prev = current; 
            current = next;
        }
        return prev;
    }
    public void reorderList(ListNode head) {
        ListNode slow =head;
        ListNode fast =head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode list1 = head;
        ListNode list2 = reverse(slow.next);
        slow.next = null;
        ListNode newhead = list1;
        while(list1!=null && list2 !=null){
            ListNode temp1 = list1;
            ListNode temp2 = list2;
            list1 = list1.next;
            list2 = list2.next;
            temp1.next = temp2;
            temp2.next = list1;
        }

    }
}
