class Solution:
    def kClosest(self, points: List[List[int]], k: int) -> List[List[int]]:
        # create a maxheap of at most k elements
        maxheap = []
        for point in points:
            d = point[0] * point[0] + point[1] * point[1]
            heapq.heappush(maxheap, (-d, point))
            if len(maxheap) > k:
                heapq.heappop(maxheap)
        return [p for d, p in maxheap]