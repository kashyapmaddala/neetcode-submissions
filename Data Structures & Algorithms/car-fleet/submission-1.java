class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] pairs = new int[position.length][2];
        for (int i = 0; i < position.length; i++) {
            pairs[i] = new int[]{position[i], speed[i]};
        }
        Stack<Double> times = new Stack<>();
        Arrays.sort(pairs, (a,b) -> Integer.compare(b[0], a[0]));
        for (int i = 0; i < position.length; i++) {
            double time = (1.0 * (target - pairs[i][0])) / (1.0 * pairs[i][1]);
            times.push(time);
            if (times.size() >= 2 && times.peek() <= times.get(times.size() - 2)) {
                times.pop();
            }
        }
        return times.size();
    }
}
