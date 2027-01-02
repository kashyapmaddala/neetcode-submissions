class Solution:
    def trap(self, height: List[int]) -> int:
        n = len(height)

        water = 0
        maxL, maxR = 0, 0
        l, r = 0, n - 1
        while l <= r:
            h = min(height[l], height[r])
            if h == height[l]:
                maxL = max(maxL, height[l])
                water += (maxL - height[l])
                l += 1
            else:
                maxR = max(maxR, height[r])
                water += (maxR - height[r])
                r -= 1
        return water