class Solution {
    public void setZeroes(int[][] matrix) {
        int[][] og_copy = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                og_copy[i][j] = matrix[i][j];
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (og_copy[i][j] == 0) {
                    System.out.printf("Row = %d, Col = %d\n", i, j);
                    for (int k = 0; k < matrix.length; k++) {
                        matrix[k][j] = 0;
                        System.out.printf("Changing (%d, %d)\n", k, j);
                    }
                    for (int k = 0; k < matrix[i].length; k++) {
                        matrix[i][k] = 0;
                        System.out.printf("Changing (%d, %d)\n", i, k);
                    }
                }
            }
        }
    }
}
