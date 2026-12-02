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
