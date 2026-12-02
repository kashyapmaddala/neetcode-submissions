class Solution {
    public boolean isValidSudoku(char[][] board) {
        // To check for all valid characters
        // not needed here since that's guaranteed in problem
        // for (char[] row : board) {
        //     for (char elem : row) {
        //         if ((elem < '1' || elem > '9') && (elem != '.')) {
        //             return false;
        //         }
        //     }
        // }
        
        Set<Character> nums = new HashSet<>();
        // checking each row to ensure it's valid
        for (int i = 0; i < 9; i++) {
            nums.clear();
            for (int j = 0; j < 9; j++) {
                char elem = board[i][j];
                if (elem != '.') {
                    if ((elem < '1' || elem > '9') || nums.contains(elem)) {
                        return false;
                    }
                    nums.add(elem);
                }
            }
        }

        // checking each column to ensure it's valid
        for (int j = 0; j < 9; j++) {
            nums.clear();
            for (int i = 0; i < 9; i++) {
                char elem = board[i][j];
                if (elem != '.') {
                    if ((elem < '1' || elem > '9') || nums.contains(elem)) {
                        return false;
                    }
                    nums.add(elem);
                }
            }
        }
        
        // each square valid
        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {
                nums.clear();
                for (int i = row; i < row + 3; i++) {
                    for (int j = col; j < col + 3; j++) {
                        if (board[i][j] != '.') {
                            if (nums.contains(board[i][j])) {
                                return false;
                            }
                            nums.add(board[i][j]);
                        }
                    }    
                }
                // if (!validSquare(board, row, col)) {
                //     return false;
                // }
            }
        }
        return true;
    }

    // public boolean validSquare(char[][] board, int start_row, int start_col) {
    //     Set<Character> nums = new HashSet<>();
    //     for (int i = start_row; i < start_row + 3; i++) {
    //         for (int j = start_col; j < start_col + 3; j++) {
    //             if (board[i][j] != '.') {
    //                 if (nums.contains(board[i][j])) {
    //                     return false;
    //                 }
    //                 nums.add(board[i][j]);
    //             }
    //         }    
    //     }
    //     return true;
    // }
}
