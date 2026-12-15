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
        
        int length = 0;
        ListNode curr = head;
        while(curr!=null){
            length+=1;
            curr = curr.next;
        }
        int stop = length-n;
        int counter = 1;
        ListNode temp = head;
        if(length==n){
            return head.next;
        }
        while(counter<stop){
            counter+=1;
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }
}
