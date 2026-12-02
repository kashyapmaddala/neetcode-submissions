/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        Map<Node, Node> map = new HashMap<>();
        Queue<Node> node_queue = new LinkedList<>();
        node_queue.add(node);
        map.put(node, new Node(node.val));

        while (!node_queue.isEmpty()) {
            Node head = node_queue.poll();
            for (Node neighbor : head.neighbors) {
                Node new_neighbor = new Node(neighbor.val);
                if (!map.containsKey(neighbor)) {
                    map.put(neighbor, new_neighbor);
                    node_queue.add(neighbor);
                }
                map.get(head).neighbors.add(map.get(neighbor));
            }
        }
        return map.get(node);
    }
}