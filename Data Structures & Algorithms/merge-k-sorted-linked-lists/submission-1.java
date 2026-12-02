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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode result = new ListNode();
        ListNode temp = result;
        Comparator<ListNode> comp = (a,b) -> Integer.compare(a.val, b.val);
        PriorityQueue<ListNode> head_heap = new PriorityQueue<>(comp);
        head_heap.addAll(Arrays.asList(lists));
        while (!head_heap.isEmpty()) {
            ListNode smallest = head_heap.poll();
            temp.next = new ListNode(smallest.val);
            temp = temp.next;
            smallest = smallest.next;
            if (smallest != null) {
                head_heap.offer(smallest);
            }
        }
        return result.next;
    }
}
