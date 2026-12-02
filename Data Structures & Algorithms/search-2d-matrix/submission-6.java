class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int lrow = 0;
        int rrow = matrix.length - 1;
        while (lrow <= rrow) {
            int mid = (lrow + rrow) >> 1;
            if (target >= matrix[mid][0] && target <= matrix[mid][matrix[0].length - 1]) {
                lrow = mid;
                rrow = mid;
                break;
            } else if (target < matrix[mid][0]) {
                rrow = mid - 1;
            } else {
                lrow = mid + 1;
            }
        }
        if (lrow > rrow) {
            return false;
        }

        int row = (lrow + rrow) >> 1;
        int l = 0;
        int r = matrix[row].length - 1;
        while (l <= r) {
            int mid = (l + r) >> 1;
            if (matrix[row][mid] == target) {
                return true;
            } else if (target > matrix[row][mid]) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return false;
    }
}
