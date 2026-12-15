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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode curr1 = list1;
        ListNode curr2 = list2;

        ListNode answerNode = new ListNode();
        ListNode headNode = answerNode;
        while(curr1!=null && curr2!=null){
            if(curr1.val<curr2.val){
                answerNode.next = curr1;
                curr1 = curr1.next;
            }
            else{
                answerNode.next = curr2;
                curr2= curr2.next;
            }
            answerNode = answerNode.next;

        }

        if(curr1 == null){
        answerNode.next = curr2;
        }
        else if(curr2 == null){
            answerNode.next =curr1;
        }
        return headNode.next;
    }
}