/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }
        Map<Node, Node> copies = new HashMap<>();
        System.out.println(copies.toString());
        Node curr = head;
        while (curr != null) {
            Node tempcopy = new Node(curr.val);
            copies.put(curr, tempcopy);
            curr = curr.next;
        }
        curr = head;
        while (curr != null) {
            Node copy = copies.get(curr);
            copy.next = copies.get(curr.next);
            copy.random = copies.get(curr.random);
            copies.put(curr, copy);
            curr = curr.next;
        }
        return copies.get(head);
    }
}
