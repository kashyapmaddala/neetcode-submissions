class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] pair = new int[2];

        int left = 0;
        int right = numbers.length - 1;
        pair[0] = 1;
        pair[1] = numbers.length;

        while (left < right) {
            int left_elem = numbers[left];
            int right_elem = numbers[right];

            if (left_elem + right_elem == target) {
                pair[0] = left + 1;
                pair[1] = right + 1;
                break;
            } else if (left_elem + right_elem < target) {
                left++;
            } else {
                right--;
            }
        }
        return pair;
    }
}
