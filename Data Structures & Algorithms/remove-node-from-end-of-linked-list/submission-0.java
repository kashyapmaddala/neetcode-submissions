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
        int size = 0;
        ListNode temp = head;
        while (temp != null) {
            size++;
            temp = temp.next;
        }
        temp = head;
        if (n == size) {
            head = head.next;
            return head;
        }
        int visited = 0;
        while (temp != null) {
            if (visited + n == size - 1) {
                temp.next = temp.next.next;
                break;
            }
            visited++;
            temp = temp.next;
        }
        return head;
    }
}
