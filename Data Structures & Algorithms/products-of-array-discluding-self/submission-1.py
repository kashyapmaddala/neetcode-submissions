class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        left = list()
        right = list()
        # left = 1
        # right = 1

        # for i in range(len(nums)):
        #     arr.append(1)
        #     for j in range(len(nums)):
        #         if j != i:
        #             arr[i] *= nums[j]
        left.append(1)
        for i in range(1, len(nums)):
            left.append(left[i-1] * nums[i-1])


        right.append(1)
        for i in range(len(nums) - 1, 0, -1):
            right.insert(0, right[0] * nums[i])

        arr = list()
        for i in range(len(nums)):
            arr.append(left[i] * right[i])
        return arr