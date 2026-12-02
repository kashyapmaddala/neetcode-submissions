class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num: nums) {
            if (!count.containsKey(num)) {
                count.put(num, 1);
            }
            else {
                count.put(num, count.get(num) + 1);
            }
        }
        
        Comparator<Map.Entry<Integer, Integer>> compTool = Map.Entry.comparingByValue();
        PriorityQueue<Map.Entry<Integer, Integer>> heap = new PriorityQueue<>(compTool);

        for (Map.Entry<Integer, Integer> entry: count.entrySet()) {
            heap.add(entry);
            if (heap.size() > k) {
                heap.poll();
            }
        }
        
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = heap.poll().getKey();
        }
        return result;
    }
}