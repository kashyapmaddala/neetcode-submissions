class UF:
    def __init__(self, n: int):
        self.parent = list(range(n))
        # self.rank = [1] * n
    
    def find(self, node):
        cur = node
        while cur != self.parent[cur]:
            self.parent[cur] = self.parent[self.parent[cur]]
            cur = self.parent[cur]
        return cur
    
    def union(self, u, v):
        pu = self.find(u)
        pv = self.find(v)
        if pu == pv:
            return False
        self.parent[pv] = pu
        return True

class Solution:
    def countComponents(self, n: int, edges: List[List[int]]) -> int:
        # union find
        uf = UF(n)
        res = n
        for u, v in edges:
            if uf.union(u,v):
                res -= 1
        return res
