class Solution {
public:
    bool isValidSudoku(vector<vector<char>>& board) {
        // ensuring each character is valid
        // for (vector<char> row : board) {
        //     for (char elem : row) {
        //         if ((elem < '1' || elem > '9') && (elem != '.')) {
        //             return false;
        //         }
        //     }
        // }

        set<char> chars;
        // rows are valid
        for (int i = 0; i < 9; i++) {
            chars.clear();
            for (int j = 0; j < 9; j++) {
                char curr = board[i][j];
                if (curr == '.') {
                    continue;
                }
                auto it = chars.find(curr);
                if (it != chars.end()) {
                    return false;
                }
                chars.insert(curr);
            }
        }

        // columns are valid
        for (int j = 0; j < 9; j++) {
            chars.clear();
            for (int i = 0; i < 9; i++) {
                char curr = board[i][j];
                if (curr == '.') {
                    continue;
                }
                auto it = chars.find(curr);
                if (it != chars.end()) {
                    return false;
                }
                chars.insert(curr);
            }
        }

        // boxes are valid
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                if (!is_valid_box(board, i, j)) {
                    return false;
                }
            }
        }

        return true;
    }

    bool is_valid_box(vector<vector<char>>& board, int s_row, int s_col) {
        set<char> char_set;
        for (int i = s_row; i < s_row + 3; i++) {
            for (int j = s_col; j < s_col + 3; j++) {
                char curr = board[i][j];
                if (curr == '.') {
                    continue;
                }
                auto it = char_set.find(curr);
                if (it != char_set.end()) {
                    return false;
                }
                char_set.insert(curr);
            }
        }
        return true;
    }
};
