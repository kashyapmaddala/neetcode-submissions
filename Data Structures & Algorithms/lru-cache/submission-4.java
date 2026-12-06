class Node {
    int key, value;
    Node prev, next;
    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class LRUCache {
    private final int capacity;
    private final Map<Integer, Node> map;
    private final Node head, tail;

    public LRUCache(int capacity) {
        this.map = new HashMap<>();
        this.capacity = capacity;
        head = new Node(0,0);
        tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        Node retnode = map.get(key);
        if (retnode.prev != head) {
            // remove from current position if not head
            this.remove(retnode);
            // move to front
            this.insertAtHead(retnode);
        }
        return map.get(key).value;
    }
    
    public void put(int key, int value) {
        // which node do we add to the front
        Node toadd;
        if (map.containsKey(key)) {
            toadd = map.get(key);
            toadd.key = key;
            toadd.value = value;

            // toadd.prev.next = toadd.next;
            // toadd.next.prev = toadd.prev;
        } else {
            toadd = new Node(key, value);
        }
        if (toadd.prev != head) {
            this.remove(toadd);
            // add it to the front
            this.insertAtHead(toadd);
        }

        map.put(key, toadd);
        while (map.size() > this.capacity) {
            Node toremove = tail.prev;
            this.remove(toremove);
            map.remove(toremove.key);             
        }
    }

    private void remove(Node node) {
        if (node.prev != null) {
            node.prev.next = node.next;
        }
        if (node.next != null) {
            node.next.prev = node.prev;
        }
    }

    private void insertAtHead(Node node) {
        node.next = head.next;
        node.prev = head;
        node.prev.next = node;
        node.next.prev = node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */