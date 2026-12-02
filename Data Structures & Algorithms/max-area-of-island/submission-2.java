class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 1) { 
                    int tempArea = dfs(grid,i,j);
                    if (tempArea > maxArea) {
                        maxArea = tempArea;
                    }
                }
            }
        }
        return maxArea;
    }

    // Breadth-First Search (uses a queue to traverse), Iterative
    public int bfs(int[][] grid, int s_row, int s_col) {
        Queue<Integer[]> index_pairs = new LinkedList<>();
        Integer[] start_pair = {s_row, s_col};
        index_pairs.offer(start_pair);
        int area = 0;
        while (!index_pairs.isEmpty()) {
            // curr[0] is the row index, curr[1] is the column index
            Integer[] curr = index_pairs.poll();
            if (curr[0] < 0 || curr[0] >= grid.length || curr[1] < 0 || curr[1] >= grid[curr[0]].length) {
                continue;
            }
            if (grid[curr[0]][curr[1]] != 1) {
                continue;
            }
            area += grid[curr[0]][curr[1]];
            grid[curr[0]][curr[1]] = 0;
            Integer[][] neighbors = {{curr[0] + 1, curr[1]}, {curr[0] - 1, curr[1]},
                {curr[0], curr[1]+1}, {curr[0], curr[1]-1}};
            for (Integer[] neighbor : neighbors) {
                index_pairs.offer(neighbor);
            }
        }
        return area;
        // Integer[] pair = index_pairs.poll();
        // System.out.printf("row = %d, col = %d\n", pair[0], pair[1]);
    }

    public int dfs(int[][] grid, int row, int col) {
        int area = 0;
        if (grid[row][col] == 1) {
            area++;
            grid[row][col] = 0;
            if (row > 0) {
                area += dfs(grid, row - 1, col);
            }
            if (col > 0) {
                area += dfs(grid, row, col - 1);
            }
            if (row < grid.length - 1) {
                area += dfs(grid, row + 1, col);
            }
            if (col < grid[row].length - 1) {
                area += dfs(grid, row, col + 1);
            } 
        }
        return area;
    }
}
