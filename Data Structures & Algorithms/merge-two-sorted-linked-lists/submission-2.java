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
        ListNode[] lists = {list1, list2};

        ListNode result = new ListNode();
        ListNode temp = result;
        int bestList = -1;
        do {
            bestList = -1;
            int minVal = 101;
            for (int i = 0; i < lists.length; i++) {
                if (lists[i] != null && lists[i].val < minVal) {
                    minVal = lists[i].val;
                    bestList = i;
                }
            }

            if (bestList != -1) {
                temp.next = new ListNode(minVal, null);
                temp = temp.next;
                if (lists[bestList] != null) {
                    lists[bestList] = lists[bestList].next;
                }
            }
        } while (bestList != -1);


        return result.next;
    }
}