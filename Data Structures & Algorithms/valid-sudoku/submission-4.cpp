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
        for (int s_row = 0; s_row < 9; s_row += 3) {
            for (int s_col = 0; s_col < 9; s_col += 3) {
                chars.clear();
                for (int i = s_row; i < s_row + 3; i++) {
                    for (int j = s_col; j < s_col + 3; j++) {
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
            }
        }

        return true;
    }
};
