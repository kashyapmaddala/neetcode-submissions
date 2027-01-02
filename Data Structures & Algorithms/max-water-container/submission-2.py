class Solution:
    def maxArea(self, heights: List[int]) -> int:
        n = len(heights)
        maxArea = 0
        l, r = 0, n-1
        while l < r:
            w = r - l
            h = min(heights[l], heights[r])
            if h * w > maxArea:
                maxArea = h * w
            if h == heights[l]:
                l += 1
            else:
                r -= 1
        return maxArea