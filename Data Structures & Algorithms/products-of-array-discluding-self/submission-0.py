class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        arr = []
        left = 1
        right = 1

        for i in range(len(nums)):
            arr.append(1)
            for j in range(len(nums)):
                if j != i:
                    arr[i] *= nums[j]
        
        return arr