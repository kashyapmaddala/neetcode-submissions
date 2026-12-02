class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> valToIndex = new HashMap<>();
        int[] ret = {-1,-1};

        for (int i = 0; i < nums.length; i++) {
            valToIndex.put(nums[i],i);
        }
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (valToIndex.keySet().contains(diff)) {
                int other_index = valToIndex.get(diff);
                if (i == other_index) {
                    continue;
                }
                ret[0] = Math.min(i, other_index);
                ret[1] = Math.max(i, other_index);
                return ret;
            }
        }
        return ret;
    }
}
