class Solution:
    def maxSubArray(self, nums: List[int]) -> int:
        best_sum = current_sum = nums[0]
        n = len(nums)
        for i in range(1, n):
            x = nums[i]
            # does adding x increase the rolling sum? if no, start over
            current_sum = max(x, current_sum + x)
            best_sum = max(current_sum, best_sum)
        return best_sum