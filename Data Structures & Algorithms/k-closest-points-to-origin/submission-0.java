class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] result = new int[k][2];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) ->
            Double.compare(a[0]*a[0] + a[1]*a[1], b[0]*b[0] + b[1]*b[1]));
        for (int[] pair : points) {
            pq.offer(pair);
        }
        for (int i = 0; i < k; i++) {
            int[] curr_pair = pq.poll();
            result[i][0] = curr_pair[0];
            result[i][1] = curr_pair[1];
        }
        return result;
    }
}
