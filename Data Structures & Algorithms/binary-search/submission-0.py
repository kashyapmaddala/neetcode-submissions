class Solution:
    def search(self, nums: List[int], target: int) -> int:
        left = 0
        right = len(nums) - 1

        while left <= right:
            med = (left + right) // 2
            print(med)
            if nums[med] == target:
                return med
            elif target > nums[med]:
                left = med + 1
            elif target < nums[med]:
                right = med - 1
        
        return -1