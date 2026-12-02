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
        ListNode newlist = new ListNode();
        ListNode curr = newlist;
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                ListNode newNext = list1.next;
                list1.next = null;
                curr.next = list1;
                curr = curr.next;
                list1 = newNext;
            } else {
                ListNode newNext = list2.next;
                list2.next = null;
                curr.next = list2;
                curr = curr.next;
                list2 = newNext;
            }
        }
        if (list1 == null) {
            curr.next = list2;
        } else {
            curr.next = list1;
        }
        return newlist.next;
    }
}