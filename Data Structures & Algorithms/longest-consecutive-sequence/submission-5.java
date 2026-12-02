class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int max_len = 1;
        Arrays.sort(nums);

        int temp_len = 1;
        for (int i = 1; i < nums.length; i++) {
            System.out.println(temp_len);
            System.out.println(max_len);
            if (nums[i] == nums[i-1]) {
                continue;
            }
            else if (nums[i] == (nums[i-1] + 1)) {
                temp_len++;
            }
            else {
                temp_len = 1;
            }
            max_len = (temp_len > max_len) ? temp_len : max_len;
        }
        return max_len;
    }
}
