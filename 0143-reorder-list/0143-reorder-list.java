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
        ListNode slow = head;
        ListNode fast = head;

        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode nextNode = slow.next;
        slow.next = null;

        ListNode pre = null;
        ListNode curr = nextNode;
        while(curr != null){
            ListNode next1 = curr.next;
            curr.next = pre;
            pre = curr;

            curr = next1;
        }
        // while(pre != null){
            
        // System.out.println(pre.val + " ");
        // pre = pre.next; 
        // }

        fast = head;
        curr = pre ;

        // System.out.println(fast.val + " " + pre.val + pre.);
        int i = 0;
        while(curr != null){
            ListNode temp1 = fast.next;
            fast.next = curr;
            ListNode temp2 = curr.next;
            curr.next = temp1;
            fast = temp1;
            curr = temp2;
     
            
        }
    }
}