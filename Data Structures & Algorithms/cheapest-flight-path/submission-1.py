class Solution:
    def findCheapestPrice(self, n: int, flights: List[List[int]], src: int, dst: int, k: int) -> int:
        INF = float("inf")
        adj = [[] for _ in range(n)]
        # build adjacency list and distances
        dist = [[INF] * (k + 5) for _ in range(n)]
        for u, v, cst in flights:
            adj[u].append([v, cst])

        # pretty much dijkstra's: repeat until empty heap
        dist[src][0] = 0
        heap = [(0, src, -1)]
        while heap:
            cost, node, stops = heapq.heappop(heap)
            # if shortest distance is to the destination, we return cost
            if dst == node:
                return cost
            # skip if there are k stops to here already
            if stops == k or dist[node][stops + 1] < cost:
                continue
            # add the neighbors to the list if the distance to them reduces
            for neighbor, w in adj[node]:
                nextCost = cost + w
                nextStops = 1 + stops
                if nextCost < dist[neighbor][nextStops + 1]:
                    dist[neighbor][nextStops + 1] = nextCost
                    heapq.heappush(heap, (nextCost, neighbor, nextStops))
        
        return -1