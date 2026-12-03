class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char val = board[i][j];
                if (val != '.') {
                    if (checkRow(val, i,j, board) || checkCol(val, i,j, board) || hasDuplicateBox(val, i, j, board))
                        return false;
                }
            }
        }
        return true;

    }

    public boolean checkRow(char val, int r, int c, char[][] board) {
        for (int i = 0; i < 9; i++) {
            if (val == board[r][i] && i!=c)
                return true;
        }
        return false;
    }

    public boolean checkCol(char val, int r,int c, char[][] board) {
        for (int i = 0; i < 9; i++) {
            if (val == board[i][c] && i!= r)
                return true;
        }
        return false;
    }

     private boolean hasDuplicateBox(char val, int r, int c, char[][] board) {
        int startRow = (r / 3) * 3;
        int startCol = (c / 3) * 3;

        for (int row = startRow; row < startRow + 3; row++) {
            for (int col = startCol; col < startCol + 3; col++) {
                if ((row != r || col != c) && board[row][col] == val) {
                    return true;
                }
            }
        }
        return false;
    }
}

