class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>();
        for (int i = 0; i < nums.length; i++) {
            if (maxHeap.size() < k) {
                maxHeap.add(nums[i]);
            }
            else {
                int top = maxHeap.peek();
                if (nums[i] > top) {
                    maxHeap.remove();
                    maxHeap.add(nums[i]);
                }
            }
        }
        return maxHeap.peek();
    }
}
