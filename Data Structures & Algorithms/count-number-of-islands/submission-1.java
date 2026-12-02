class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '1') { 
                    bfs(grid,i,j);
                    count++;
                }
            }
        }
        return count;
    }

    // Breadth-First Search (uses a queue to traverse), Iterative
    public void bfs(char[][] grid, int s_row, int s_col) {
        Queue<Integer[]> index_pairs = new LinkedList<>();
        Integer[] start_pair = {s_row, s_col};
        index_pairs.offer(start_pair);
        while (!index_pairs.isEmpty()) {
            // curr[0] is the row index, curr[1] is the column index
            Integer[] curr = index_pairs.poll();
            if (curr[0] < 0 || curr[0] >= grid.length || curr[1] < 0 || curr[1] >= grid[curr[0]].length) {
                continue;
            }
            if (grid[curr[0]][curr[1]] != '1') {
                continue;
            }
            grid[curr[0]][curr[1]] = '0';
            Integer[][] neighbors = {{curr[0] + 1, curr[1]}, {curr[0] - 1, curr[1]},
                {curr[0], curr[1]+1}, {curr[0], curr[1]-1}};
            for (Integer[] neighbor : neighbors) {
                index_pairs.offer(neighbor);
            }
        }
        // Integer[] pair = index_pairs.poll();
        // System.out.printf("row = %d, col = %d\n", pair[0], pair[1]);
    }

    public void dfs(char[][] grid, int row, int col) {
        if (grid[row][col] == '1') {
            grid[row][col] = 'x';
            if (row > 0) {
                dfs(grid, row - 1, col);
            }
            if (col > 0) {
                dfs(grid, row, col - 1);
            }
            if (row < grid.length - 1) {
                dfs(grid, row + 1, col);
            }
            if (col < grid[row].length - 1) {
                dfs(grid, row, col + 1);
            } 
        }
    }
}
