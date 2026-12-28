class Node:
    def __init__(self, key: int, value: int):
        self.key, self.value = key, value
        self.prev = self.next = None

class LRUCache:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.map = {}
        self.head = Node(0, 0)
        self.tail = Node(0, 0)  
        self.head.next = self.tail
        self.tail.next = self.head      

    def get(self, key: int) -> int:
        if key not in self.map:
            return -1
        ret = self.map[key]
        if ret.prev != self.head:
            self.remove(ret)
            self.insert_head(ret)
        return ret.value

    def put(self, key: int, value: int) -> None:
        node = None
        if key in self.map:
            node = self.map[key]
            node.value = value
        else:
            node = Node(key, value)
            self.map[key] = node
        
        if node.prev != self.head:
            self.remove(node)
            self.insert_head(node)

        while len(self.map) > self.capacity:
            lru = self.tail.prev
            self.remove(lru)
            del self.map[lru.key]
         

    def remove(self, node: Node):
        if node.prev:
            node.prev.next = node.next
        if node.next:
            node.next.prev = node.prev
    
    def insert_head(self, node: Node):
        node.next = self.head.next
        node.prev = self.head
        node.prev.next = node
        node.next.prev = node