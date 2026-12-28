import heapq

class Solution:
    def maxSlidingWindow(self, nums: List[int], k: int) -> List[int]:
        heap = []
        li = []
        n = len(nums)
        for i in range(n):
            # default is min heap
            # so push -nums[i] for maxheap
            heapq.heappush(heap, (-nums[i], i))
            if i >= k - 1:
                while heap[0][1] <= i - k:
                    heapq.heappop(heap)
                li.append(-heap[0][0])
        
        return li