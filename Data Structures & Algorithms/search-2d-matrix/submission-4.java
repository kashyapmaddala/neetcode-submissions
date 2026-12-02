class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int lrow = 0;
        int rrow = matrix.length - 1;
        while (lrow <= rrow) {
            int midrow = (lrow + rrow) / 2;
            if (target >= matrix[midrow][0] && target <= matrix[midrow][matrix[0].length - 1]) {
                lrow = midrow;
                rrow = midrow;
                break;
            } else if (target < matrix[midrow][0]) {
                rrow = midrow - 1;
            } else if (target > matrix[midrow][matrix[0].length - 1]) {
                lrow = midrow + 1;
            }
        }
        if (lrow > rrow) {
            return false;
        }

        int row = (lrow + rrow) / 2;
        int lcol = 0;
        int rcol = matrix[row].length - 1;
        while (lcol <= rcol) {
            int midcol = (lcol + rcol) / 2;
            if (target == matrix[row][midcol]) {
                return true;
            } else if (target < matrix[row][midcol]) {
                rcol = midcol - 1;
            } else {
                lcol = midcol + 1;
            }
        }
        
        return false;
    }
}
