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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode result = new ListNode();
        ListNode ptr = result;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int digit = carry;
            if (l1 != null) {
                digit += l1.val;
            }
            if (l2 != null) {
                digit += l2.val;
            }
            if (0 <= digit && digit <= 9) {
                ptr.next = new ListNode(digit);
                ptr = ptr.next;
                carry = 0;
            }
            else {
                carry = digit / 10;
                ptr.next = new ListNode(digit % 10);
                ptr = ptr.next;
            }
            if (l1 != null) {
                l1 = l1.next;
            }
            if (l2 != null) {
                l2 = l2.next;
            }
        }
        // while (l1 != null && l2 != null) {
        //     int digit = l1.val + l2.val + carry;
        //     if (0 <= digit && digit <= 9) {
        //         ptr.next = new ListNode(digit);
        //         ptr = ptr.next; 
        //         carry = 0;
        //     }
        //     else {
        //         carry = digit / 10;
        //         ptr.next = new ListNode(digit % 10);
        //         ptr = ptr.next;
        //     }
        //     l1 = l1.next;
        //     l2 = l2.next;
        // }
        // if (l1 == null && l2 == null) {
        //     while (carry > 0) {
        //         ptr.next = new ListNode(carry % 10);
        //         ptr = ptr.next;
        //         carry /= 10;
        //     }
        // }
        // else if (l1 == null) {
        //     l2.val += carry;
        //     ListNode temp = l2;
        //     int temp_carry = 0;
        //     while (temp != null && (temp.val < 0 || temp.val > 9)) {
        //         temp_carry = temp.val / 10;
        //         temp.val = (temp.val % 10) + temp_carry;
        //         temp = temp.next; 
        //     }
        //     ptr.next = l2;
        // }
        // else {
        //     l1.val += carry;
        //     ListNode temp = l1;
        //     int temp_carry = 0;
        //     while (temp != null && (temp.val < 0 || temp.val > 9)) {
        //         temp_carry = temp.val / 10;
        //         temp.val = (temp.val % 10) + temp_carry;
        //         temp = temp.next; 
        //     }
        //     ptr.next = l1;
        // }
        return result.next;
    }
}
