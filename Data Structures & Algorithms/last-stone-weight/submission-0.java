class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int stone : stones) {
            heap.offer(stone);
        }

        while (heap.size() > 1) {
            int stone1 = heap.poll();
            int stone2 = heap.poll();
            if (stone1 != stone2) {
                int newWeight = (int) Math.abs(stone1 - stone2);
                heap.offer(newWeight);
            }
        }

        if (heap.isEmpty()) {
            return 0;
        }
        return heap.peek();
    }
}
