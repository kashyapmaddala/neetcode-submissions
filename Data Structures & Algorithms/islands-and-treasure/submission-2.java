class Solution {
    private int INF = Integer.MAX_VALUE;
    
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    queue.add(new int[] {i, j});
                }
            }
        }
        int[][] directions = {{-1,0},{0,-1},{1,0},{0,1}};
        while (!queue.isEmpty()) {
            int[] coord = queue.poll();
            for (int[] dir : directions) {
                int r = coord[0] + dir[0];
                int c = coord[1] + dir[1];
                if (r >= m || c >= n || r < 0 || c < 0 || grid[r][c] != INF) {
                    continue;
                }
                queue.add(new int[] {r,c});
                grid[r][c] = grid[coord[0]][coord[1]] + 1;
            }
        }
    }
    
}
