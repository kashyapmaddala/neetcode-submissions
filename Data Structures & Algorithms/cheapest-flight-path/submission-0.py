class Solution:
    def findCheapestPrice(self, n: int, flights: List[List[int]], src: int, dst: int, k: int) -> int:
        INF = float("inf")
        adj = [[] for _ in range(n)]
        dist = [[INF] * (k + 5) for _ in range(n)]
        for u, v, cst in flights:
            adj[u].append([v, cst])

        dist[src][0] = 0
        heap = [(0, src, -1)]
        while heap:
            cost, node, stops = heapq.heappop(heap)
            if dst == node:
                return cost
            if stops == k or dist[node][stops + 1] < cost:
                continue
            for neighbor, w in adj[node]:
                nextCost = cost + w
                nextStops = 1 + stops
                if dist[neighbor][nextStops + 1] > nextCost:
                    dist[neighbor][nextStops + 1] = nextCost
                    heapq.heappush(heap, (nextCost, neighbor, nextStops))
        
        return -1



        # shortest_distances = {}
        # shortest_stops = {}
        # for i in range(n):
        #     shortest_distances[i] = -1
        #     shortest_stops[i] = -1
        
        # # Pretty much dijkstra's but don't update shortest distance if stops > k
        # dq = deque()
        # shortest_distances[src] = 0
        