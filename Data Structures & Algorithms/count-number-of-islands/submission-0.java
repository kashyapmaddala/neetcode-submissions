class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '1') { 
                    dfs(grid,i,j);
                    count++;
                }
            }
        }
        return count;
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
