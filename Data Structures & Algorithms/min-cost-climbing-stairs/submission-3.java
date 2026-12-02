class Solution {
    int[] mins;

    public int minCostClimbingStairs(int[] cost) {
        mins = new int[cost.length];
        Arrays.fill(mins, -1);
        return Math.min(dfs(0, cost), dfs(1, cost));
    }

    private int dfs(int i, int[] cost) {
        if (i >= cost.length || i < 0) {
            return 0;
        }
        if (mins[i] != -1) {
            return mins[i];
        }
        mins[i] = cost[i] + Math.min(dfs(i + 1, cost), dfs(i + 2, cost));
        return mins[i];
    }
}
