class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') continue;
                System.out.println(board[i][j] + " result: " + noDupe(board, board[i][j], i, j));
                if (!noDupe(board, board[i][j], i, j)) return false;
            }
        }
        return true;

    }

    public boolean noDupe(char[][] board, char num, int row, int col) {
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == num && i != row) return false;
            if (board[row][i] == num && i != col) return false;
            if (board[3 * (row / 3) + i % 3][3 * (col / 3) + i / 3] == num && 
                3 * (row / 3) + i % 3 != row && 
                3 * (col / 3) + i / 3 != col) return false;
        }
        return true;
    }
}
